import { Component, computed, DestroyRef, effect, inject, OnInit, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { catchError, debounceTime, EMPTY, Subject, switchMap } from 'rxjs';
import { BankRules, Parameter, PurchaseAnalysis, PurchaseApi, PurchaseInput } from './purchase-api';
import {
  CHECK_LABELS,
  COST_FACTOR_DEFINITIONS,
  CostFactorDefinition,
  NOTARY_FEE_CODE,
} from './parameter-labels';
import { AmountSlider } from './amount-slider';
import { InfoTip } from './info-tip';

const CANTON_CODE = 'VD';
const ANALYSIS_DEBOUNCE_MS = 300;
const PERCENT_PRECISION = 6;

interface CostFactorState extends CostFactorDefinition {
  enabled: boolean;
  percent: number | null;
  sourceUrl: string | null;
}

interface BankRuleExplanation {
  title: string;
  value: string;
  text: string;
  sourceUrl: string | null;
}

@Component({
  selector: 'app-purchase-form',
  imports: [AmountSlider, InfoTip],
  templateUrl: './purchase-form.html',
  styleUrl: './purchase-form.scss',
})
export class PurchaseForm implements OnInit {
  private readonly purchaseApi = inject(PurchaseApi);
  private readonly destroyRef = inject(DestroyRef);
  private readonly inputChanges = new Subject<PurchaseInput>();
  private readonly parametersByCode = signal(new Map<string, Parameter>());

  protected readonly checkLabels = CHECK_LABELS;
  protected readonly notaryFeeCode = NOTARY_FEE_CODE;
  protected readonly notaryQuote = signal<number | null>(null);
  protected readonly showNotaryQuote = signal(false);
  protected readonly price = signal(1_000_000);
  protected readonly ownFunds = signal(250_000);
  protected readonly usesPillar2 = signal(false);
  protected readonly pillar2Funds = signal(0);
  protected readonly grossAnnualIncome = signal(200_000);
  protected readonly maintenancePercent = signal<number>(0);
  protected readonly costFactors = signal<CostFactorState[]>([]);
  protected readonly analysis = signal<PurchaseAnalysis | null>(null);
  protected readonly errorMessage = signal<string | null>(null);
  protected readonly loaded = signal(false);

  protected readonly maintenanceNote = computed(
    () =>
      `Soit environ ${this.formatCurrency((this.price() * this.maintenancePercent()) / 100)} par an.`,
  );

  protected readonly maintenanceDefault = computed(() => {
    const maintenance = this.parametersByCode().get('MAINTENANCE_RATE');
    if (!maintenance) {
      return null;
    }
    return { percent: toPercent(maintenance.value), sourceUrl: maintenance.sourceUrl };
  });

  protected readonly bankRuleExplanations = computed<BankRuleExplanation[]>(() => {
    const minOwnFunds = this.parametersByCode().get('MIN_OWN_FUNDS_RATE');
    const minHardEquity = this.parametersByCode().get('MIN_HARD_EQUITY_RATE');
    const notionalRate = this.parametersByCode().get('NOTIONAL_INTEREST_RATE');
    const maxIncomeRatio = this.parametersByCode().get('MAX_INCOME_RATIO');
    const amortizationTarget = this.parametersByCode().get('AMORTIZATION_TARGET_LTV');
    const amortizationYears = this.parametersByCode().get('AMORTIZATION_YEARS');
    if (
      !minOwnFunds ||
      !minHardEquity ||
      !notionalRate ||
      !maxIncomeRatio ||
      !amortizationTarget ||
      !amortizationYears
    ) {
      return [];
    }
    return [
      {
        title: 'Apport minimum',
        value: formatPercent(minOwnFunds.value),
        text: `Vous apportez au moins ${formatPercent(minOwnFunds.value)} du prix avec votre propre argent, plus tous les frais d'achat.`,
        sourceUrl: minOwnFunds.sourceUrl,
      },
      {
        title: 'Apport hors 2e pilier',
        value: formatPercent(minHardEquity.value),
        text: `Au moins ${formatPercent(minHardEquity.value)} du prix doit venir de votre épargne, pas de votre caisse de pension.`,
        sourceUrl: minHardEquity.sourceUrl,
      },
      {
        title: 'Taux de sécurité',
        value: formatPercent(notionalRate.value),
        text: `Même si les taux actuels sont plus bas, la banque vérifie que vous pourriez payer avec un taux de ${formatPercent(notionalRate.value)}, au cas où ils remonteraient.`,
        sourceUrl: notionalRate.sourceUrl,
      },
      {
        title: 'Part maximale du revenu',
        value: formatPercent(maxIncomeRatio.value),
        text: `Le coût annuel calculé par la banque (intérêts au taux de sécurité, entretien et remboursement) ne doit pas dépasser ${formatPercent(maxIncomeRatio.value)} de votre revenu brut.`,
        sourceUrl: maxIncomeRatio.sourceUrl,
      },
      {
        title: 'Remboursement obligatoire',
        value: `${amortizationYears.value} ans`,
        text: `En ${amortizationYears.value} ans, vous remboursez l'emprunt jusqu'à ce qu'il ne dépasse plus ${formatFraction(amortizationTarget.value)} du prix. Le reste peut rester emprunté sans limite de durée.`,
        sourceUrl: amortizationTarget.sourceUrl,
      },
    ];
  });

  private readonly currencyFormat = new Intl.NumberFormat('fr-CH', {
    style: 'currency',
    currency: 'CHF',
    maximumFractionDigits: 0,
  });

  constructor() {
    effect(() => {
      if (this.loaded()) {
        this.inputChanges.next(this.buildInput());
      }
    });
  }

  ngOnInit(): void {
    this.inputChanges
      .pipe(
        debounceTime(ANALYSIS_DEBOUNCE_MS),
        switchMap((input) =>
          this.purchaseApi.analyse(input).pipe(
            catchError(() => {
              this.analysis.set(null);
              this.errorMessage.set(
                'Calcul impossible : vérifiez les montants et les taux saisis.',
              );
              return EMPTY;
            }),
          ),
        ),
        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe((purchaseAnalysis) => {
        this.errorMessage.set(null);
        this.analysis.set(purchaseAnalysis);
      });

    this.purchaseApi.loadParameters(CANTON_CODE).subscribe({
      next: (parameters) => {
        this.applyParameters(parameters);
        this.loaded.set(true);
      },
      error: () => this.errorMessage.set('Impossible de charger les paramètres du canton.'),
    });
  }

  protected toggleCostFactor(code: string, enabled: boolean): void {
    this.updateCostFactor(code, { enabled });
  }

  protected typeNotaryQuote(rawValue: string): void {
    const normalized = rawValue.trim().replace(/[\s']/g, '').replace(',', '.');
    const quote = normalized === '' ? null : Number(normalized);
    if (quote !== null && (Number.isNaN(quote) || quote < 0)) {
      return;
    }
    this.notaryQuote.set(quote);
  }

  protected useOfficialNotaryTariff(): void {
    this.notaryQuote.set(null);
    this.showNotaryQuote.set(false);
  }

  protected sourceUrlOf(factor: CostFactorState): string | null {
    if (factor.code === NOTARY_FEE_CODE) {
      return this.analysis()?.costLines.find((line) => line.code === factor.code)?.sourceUrl ?? null;
    }
    return factor.sourceUrl;
  }

  protected costAmount(code: string): number {
    return this.analysis()?.costLines.find((line) => line.code === code)?.amount ?? 0;
  }

  protected formatCurrency(amount: number): string {
    return this.currencyFormat.format(amount);
  }

  protected formatRate(percent: number | null): string {
    if (percent === null) {
      return '';
    }
    return new Intl.NumberFormat('fr-CH', { maximumFractionDigits: 4 }).format(percent);
  }

  protected formatCheckValue(code: string, value: number): string {
    return code === 'INCOME_RATIO' ? formatPercent(value) : this.formatCurrency(value);
  }

  private updateCostFactor(code: string, changes: Partial<CostFactorState>): void {
    this.costFactors.update((factors) =>
      factors.map((factor) => (factor.code === code ? { ...factor, ...changes } : factor)),
    );
  }

  private applyParameters(parameters: Parameter[]): void {
    const parametersByCode = new Map(parameters.map((parameter) => [parameter.code, parameter]));
    this.parametersByCode.set(parametersByCode);
    const maintenance = parametersByCode.get('MAINTENANCE_RATE');
    this.maintenancePercent.set(maintenance ? toPercent(maintenance.value) : 0);
    this.costFactors.set(
      COST_FACTOR_DEFINITIONS.map((definition) => {
        const parameter = parametersByCode.get(definition.code);
        return {
          ...definition,
          enabled: parameter !== undefined || definition.code === NOTARY_FEE_CODE,
          percent: parameter ? toPercent(parameter.value) : null,
          sourceUrl: parameter?.sourceUrl ?? null,
        };
      }),
    );
  }

  private buildInput(): PurchaseInput {
    const parametersByCode = this.parametersByCode();
    const valueOf = (code: string): number => parametersByCode.get(code)?.value ?? NaN;
    const bankRules: BankRules = {
      minOwnFundsRate: valueOf('MIN_OWN_FUNDS_RATE'),
      minHardEquityRate: valueOf('MIN_HARD_EQUITY_RATE'),
      amortizationTargetLtv: valueOf('AMORTIZATION_TARGET_LTV'),
      amortizationYears: valueOf('AMORTIZATION_YEARS'),
      notionalInterestRate: valueOf('NOTIONAL_INTEREST_RATE'),
      maintenanceRate: toFraction(this.maintenancePercent()) ?? NaN,
      maxIncomeRatio: valueOf('MAX_INCOME_RATIO'),
    };
    return {
      cantonCode: CANTON_CODE,
      price: this.price(),
      ownFunds: this.ownFunds(),
      pillar2Funds: this.usesPillar2() ? this.pillar2Funds() : 0,
      grossAnnualIncome: this.grossAnnualIncome(),
      costFactors: this.costFactors().map((factor) => ({
        code: factor.code,
        enabled: factor.enabled,
        rate: toFraction(factor.percent),
        amount: factor.code === NOTARY_FEE_CODE ? this.notaryQuote() : null,
      })),
      bankRules,
    };
  }
}

function toPercent(fraction: number): number {
  return Number((fraction * 100).toFixed(PERCENT_PRECISION));
}

function toFraction(percent: number | null): number | null {
  if (percent === null) {
    return null;
  }
  return Number((percent / 100).toFixed(PERCENT_PRECISION + 2));
}

function formatPercent(fraction: number): string {
  return new Intl.NumberFormat('fr-CH', { style: 'percent', maximumFractionDigits: 1 }).format(
    fraction,
  );
}

function formatFraction(fraction: number): string {
  const knownFractions: Record<string, string> = {
    '0.666667': 'deux tiers (2/3)',
    '0.5': 'la moitié',
  };
  return knownFractions[fraction.toString()] ?? formatPercent(fraction);
}
