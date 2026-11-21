import { Component, DestroyRef, inject, OnInit, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { FormsModule } from '@angular/forms';
import { catchError, debounceTime, EMPTY, Subject, switchMap } from 'rxjs';
import { BankRules, Parameter, PurchaseAnalysis, PurchaseApi, PurchaseInput } from './purchase-api';
import {
  BANK_RULE_DEFINITIONS,
  BankRuleDefinition,
  CHECK_LABELS,
  COST_FACTOR_DEFINITIONS,
  CostFactorDefinition,
} from './parameter-labels';

const CANTON_CODE = 'VD';
const ANALYSIS_DEBOUNCE_MS = 300;
const PERCENT_PRECISION = 6;

interface CostFactorState extends CostFactorDefinition {
  enabled: boolean;
  percent: number | null;
  sourceUrl: string | null;
}

interface BankRuleState extends BankRuleDefinition {
  displayValue: number | null;
  sourceUrl: string | null;
}

@Component({
  selector: 'app-purchase-form',
  imports: [FormsModule],
  templateUrl: './purchase-form.html',
  styleUrl: './purchase-form.scss',
})
export class PurchaseForm implements OnInit {
  private readonly purchaseApi = inject(PurchaseApi);
  private readonly destroyRef = inject(DestroyRef);
  private readonly inputChanges = new Subject<PurchaseInput>();

  protected readonly checkLabels = CHECK_LABELS;
  protected readonly price = signal(1_000_000);
  protected readonly ownFunds = signal(250_000);
  protected readonly pillar2Funds = signal(50_000);
  protected readonly grossAnnualIncome = signal(200_000);
  protected readonly costFactors = signal<CostFactorState[]>([]);
  protected readonly bankRules = signal<BankRuleState[]>([]);
  protected readonly analysis = signal<PurchaseAnalysis | null>(null);
  protected readonly errorMessage = signal<string | null>(null);

  private readonly currencyFormat = new Intl.NumberFormat('fr-CH', {
    style: 'currency',
    currency: 'CHF',
    maximumFractionDigits: 0,
  });
  private readonly percentFormat = new Intl.NumberFormat('fr-CH', {
    style: 'percent',
    maximumFractionDigits: 1,
  });

  ngOnInit(): void {
    this.inputChanges
      .pipe(
        debounceTime(ANALYSIS_DEBOUNCE_MS),
        switchMap((input) =>
          this.purchaseApi.analyse(input).pipe(
            catchError(() => {
              this.analysis.set(null);
              this.errorMessage.set('Calcul impossible : vérifiez les valeurs saisies.');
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
        this.applyDefaults(parameters);
        this.recalculate();
      },
      error: () => this.errorMessage.set('Impossible de charger les paramètres du canton.'),
    });
  }

  protected updateCostFactor(code: string, changes: Partial<CostFactorState>): void {
    this.costFactors.update((factors) =>
      factors.map((factor) => (factor.code === code ? { ...factor, ...changes } : factor)),
    );
    this.recalculate();
  }

  protected updateBankRule(code: string, displayValue: number | null): void {
    this.bankRules.update((rules) =>
      rules.map((rule) => (rule.code === code ? { ...rule, displayValue } : rule)),
    );
    this.recalculate();
  }

  protected recalculate(): void {
    this.inputChanges.next(this.buildInput());
  }

  protected costAmount(code: string): number {
    return this.analysis()?.costLines.find((line) => line.code === code)?.amount ?? 0;
  }

  protected formatCurrency(amount: number): string {
    return this.currencyFormat.format(amount);
  }

  protected formatCheckValue(code: string, value: number): string {
    return code === 'INCOME_RATIO'
      ? this.percentFormat.format(value)
      : this.currencyFormat.format(value);
  }

  private applyDefaults(parameters: Parameter[]): void {
    const parametersByCode = new Map(parameters.map((parameter) => [parameter.code, parameter]));
    this.costFactors.set(
      COST_FACTOR_DEFINITIONS.map((definition) => {
        const parameter = parametersByCode.get(definition.code);
        return {
          ...definition,
          enabled: parameter !== undefined,
          percent: parameter ? toPercent(parameter.value) : null,
          sourceUrl: parameter?.sourceUrl ?? null,
        };
      }),
    );
    this.bankRules.set(
      BANK_RULE_DEFINITIONS.map((definition) => {
        const parameter = parametersByCode.get(definition.code);
        let displayValue: number | null = null;
        if (parameter) {
          displayValue =
            definition.unit === 'percent' ? toPercent(parameter.value) : parameter.value;
        }
        return { ...definition, displayValue, sourceUrl: parameter?.sourceUrl ?? null };
      }),
    );
  }

  private buildInput(): PurchaseInput {
    const bankRules = Object.fromEntries(
      this.bankRules().map((rule) => [
        rule.field,
        rule.unit === 'percent' ? toFraction(rule.displayValue) : rule.displayValue,
      ]),
    ) as unknown as BankRules;
    return {
      price: this.price(),
      ownFunds: this.ownFunds(),
      pillar2Funds: this.pillar2Funds(),
      grossAnnualIncome: this.grossAnnualIncome(),
      costFactors: this.costFactors().map((factor) => ({
        code: factor.code,
        enabled: factor.enabled,
        rate: toFraction(factor.percent),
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
