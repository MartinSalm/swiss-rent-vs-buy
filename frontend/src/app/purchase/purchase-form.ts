import {
  Component,
  computed,
  DestroyRef,
  effect,
  ElementRef,
  inject,
  linkedSignal,
  OnInit,
  signal,
  viewChild,
} from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { catchError, debounceTime, EMPTY, forkJoin, of, Subject, switchMap } from 'rxjs';
import {
  BankRules,
  Canton,
  Commune,
  ComparisonAssumptions,
  ComparisonInput,
  ComparisonResponse,
  Parameter,
  PurchaseApi,
  PurchaseInput,
} from './purchase-api';
import {
  ASSUMPTION_DEFINITIONS,
  AssumptionDefinition,
  CHECK_LABELS,
  COST_FACTOR_DEFINITIONS,
  CostFactorDefinition,
  CANTON_LABELS,
  DEFAULT_CANTON_CODE,
  ETF_INDEX_OPTIONS,
  NOTARY_FEE_CODE,
  PRIMARY_RESIDENCE_RELIEF_CODE,
} from './parameter-labels';
import { ComparisonChart } from './comparison-chart';
import { AmountSlider } from './amount-slider';
import { InfoTip } from './info-tip';
import { TranslatePipe } from '../i18n/translate.pipe';
import { TranslationService } from '../i18n/translation.service';
import { TranslationKey } from '../i18n/translations';
import { compactLayoutSignal } from '../compact-layout';

const ANALYSIS_DEBOUNCE_MS = 300;
const PERCENT_PRECISION = 6;
const PRICE_ROUNDING = 10_000;
const RENT_ROUNDING = 50;
const INITIAL_MONTHLY_RENT = 2_500;

interface CostFactorState extends CostFactorDefinition {
  enabled: boolean;
  percent: number | null;
  sourceUrl: string | null;
}

interface HomeLocation {
  cantonCode: string;
  communeBfsNumber: number | null;
}

interface AssumptionState extends AssumptionDefinition {
  defaultPercent: number;
  sourceUrl: string;
  privateSource: boolean;
}

interface SurfaceEstimate {
  pricePerM2: Parameter;
  rentPerM2: Parameter;
}

type CollapsibleSection = 'costs' | 'assumptions' | 'rules';

interface BankRuleExplanation {
  title: string;
  value: string;
  text: string;
  sourceUrl: string | null;
}

@Component({
  selector: 'app-purchase-form',
  imports: [AmountSlider, InfoTip, ComparisonChart, TranslatePipe],
  templateUrl: './purchase-form.html',
  styleUrl: './purchase-form.scss',
})
export class PurchaseForm implements OnInit {
  private readonly purchaseApi = inject(PurchaseApi);
  private readonly translation = inject(TranslationService);
  private readonly destroyRef = inject(DestroyRef);
  private readonly inputChanges = new Subject<ComparisonInput>();
  private readonly locationChanges = new Subject<HomeLocation>();
  private readonly parametersByCode = signal(new Map<string, Parameter>());

  protected readonly checkLabels = CHECK_LABELS;
  protected readonly notaryFeeCode = NOTARY_FEE_CODE;
  protected readonly primaryResidenceReliefCode = PRIMARY_RESIDENCE_RELIEF_CODE;
  protected readonly notaryQuote = signal<number | null>(null);
  protected readonly showNotaryQuote = signal(false);
  protected readonly cantons = signal<Canton[]>([]);
  protected readonly cantonCode = signal(DEFAULT_CANTON_CODE);
  protected readonly communes = signal<Commune[]>([]);
  protected readonly communeBfsNumber = signal<number | null>(null);
  protected readonly price = signal(1_000_000);
  protected readonly ownFunds = signal(250_000);
  protected readonly usesPillar2 = signal(false);
  protected readonly pillar2Funds = linkedSignal<number, number>({
    source: this.ownFunds,
    computation: (ownFunds, previous) => Math.min(previous?.value ?? 0, ownFunds),
  });
  protected readonly grossAnnualIncome = signal(200_000);
  protected readonly monthlyBudget = signal(5_000);
  protected readonly horizonYears = signal(25);
  protected readonly showSurfaceHelper = signal(false);
  protected readonly surfaceM2 = signal<number | null>(null);
  protected readonly etfIndexOptions = ETF_INDEX_OPTIONS;
  protected readonly etfIndexCode = signal(ETF_INDEX_OPTIONS[0].code);
  protected readonly assumptionPercents = signal<Record<string, number>>({});
  protected readonly assumptions = computed<AssumptionState[]>(() =>
    ASSUMPTION_DEFINITIONS.flatMap((definition) => {
      const etfIndex = ETF_INDEX_OPTIONS.find((option) => option.code === this.etfIndexCode());
      const isEtf = definition.field === 'etfReturnRate' && etfIndex !== undefined;
      const code = isEtf ? etfIndex.code : definition.code;
      const parameter = this.parametersByCode().get(code);
      if (!parameter) {
        return [];
      }
      return [
        {
          ...definition,
          code,
          hint: isEtf ? etfIndex.hint : definition.hint,
          defaultPercent: toPercent(parameter.value),
          sourceUrl: parameter.sourceUrl,
          privateSource: parameter.sourceKind === 'PRIVATE',
        },
      ];
    }),
  );
  protected readonly costFactors = signal<CostFactorState[]>([]);
  protected readonly comparison = signal<ComparisonResponse | null>(null);
  protected readonly analysis = computed(() => this.comparison()?.purchase ?? null);
  protected readonly firstYear = computed(() => this.comparison()?.years[1] ?? null);
  protected readonly errorMessage = signal<TranslationKey | null>(null);
  protected readonly loaded = signal(false);
  protected readonly isCompact = compactLayoutSignal();
  private readonly resultCard = viewChild.required<ElementRef<HTMLElement>>('resultCard');
  protected readonly openSections = signal<Record<CollapsibleSection, boolean>>({
    costs: false,
    assumptions: true,
    rules: false,
  });

  protected readonly surfaceEstimate = computed<SurfaceEstimate | null>(() => {
    const pricePerM2 = this.parametersByCode().get('MARKET_PRICE_PER_M2');
    const rentPerM2 = this.parametersByCode().get('MARKET_RENT_PER_M2_MONTHLY');
    return pricePerM2 && rentPerM2 ? { pricePerM2, rentPerM2 } : null;
  });

  private readonly monthlyRentPerPriceFranc = computed(() => {
    const estimate = this.surfaceEstimate();
    return estimate ? estimate.rentPerM2.value / estimate.pricePerM2.value : null;
  });

  protected readonly monthlyRent = linkedSignal<{ price: number; ratio: number | null }, number>({
    source: () => ({ price: this.price(), ratio: this.monthlyRentPerPriceFranc() }),
    computation: ({ price, ratio }, previous) =>
      ratio === null
        ? (previous?.value ?? INITIAL_MONTHLY_RENT)
        : roundTo(price * ratio, RENT_ROUNDING),
  });

  protected readonly rentEstimateNote = computed(() => {
    const estimate = this.surfaceEstimate();
    if (!estimate) {
      return undefined;
    }
    return this.translation.translate('home.rentEstimateNote', {
      place: this.marketPlace(),
      pricePerM2: this.formatCurrency(estimate.pricePerM2.value),
      rentPerM2: this.formatRentPerM2(estimate.rentPerM2.value),
    });
  });

  protected readonly marketPlace = computed(() => {
    const rentPerM2 = this.surfaceEstimate()?.rentPerM2;
    const commune = this.communes().find(
      (candidate) => candidate.bfsNumber === rentPerM2?.communeBfsNumber,
    );
    return commune
      ? commune.name
      : this.translation.translate('home.cantonAverage', {
          canton: this.cantonName(this.cantonCode()),
        });
  });

  protected readonly primaryResidenceMaxPrice = computed(() => {
    const maxPrice = this.parametersByCode().get('PRIMARY_RESIDENCE_MAX_PRICE');
    return maxPrice ? this.formatCurrency(maxPrice.value) : '';
  });

  protected readonly verdict = computed(() => {
    const comparison = this.comparison();
    if (!comparison) {
      return null;
    }
    const lastYear = comparison.years[comparison.years.length - 1];
    const difference = {
      years: lastYear.year,
      amount: this.formatCurrency(Math.abs(lastYear.buyerNetWorth - lastYear.renterNetWorth)),
    };
    if (comparison.crossingYear === null) {
      return {
        buyWins: false,
        title: this.translation.translate('comparison.rentWins', { years: lastYear.year }),
        detail: this.translation.translate('comparison.rentWinsDetail', difference),
      };
    }
    const title =
      comparison.crossingYear === 0
        ? this.translation.translate('comparison.buyWinsFromStart')
        : this.translation.translate('comparison.buyWinsAfter', { years: comparison.crossingYear });
    return {
      buyWins: true,
      title,
      detail: this.translation.translate('comparison.buyWinsDetail', difference),
    };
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
    const translate = this.translation.translate.bind(this.translation);
    const percentOf = (parameter: Parameter): string => this.formatPercent(parameter.value);
    return [
      {
        title: translate('rules.minOwnFundsTitle'),
        value: percentOf(minOwnFunds),
        text: translate('rules.minOwnFundsText', { rate: percentOf(minOwnFunds) }),
        sourceUrl: minOwnFunds.sourceUrl,
      },
      {
        title: translate('rules.hardEquityTitle'),
        value: percentOf(minHardEquity),
        text: translate('rules.hardEquityText', { rate: percentOf(minHardEquity) }),
        sourceUrl: minHardEquity.sourceUrl,
      },
      {
        title: translate('rules.notionalRateTitle'),
        value: percentOf(notionalRate),
        text: translate('rules.notionalRateText', { rate: percentOf(notionalRate) }),
        sourceUrl: notionalRate.sourceUrl,
      },
      {
        title: translate('rules.maxIncomeRatioTitle'),
        value: percentOf(maxIncomeRatio),
        text: translate('rules.maxIncomeRatioText', { rate: percentOf(maxIncomeRatio) }),
        sourceUrl: maxIncomeRatio.sourceUrl,
      },
      {
        title: translate('rules.amortizationTitle'),
        value: translate('rules.amortizationValue', { years: amortizationYears.value }),
        text: translate('rules.amortizationText', {
          years: amortizationYears.value,
          fraction: this.formatFraction(amortizationTarget.value),
        }),
        sourceUrl: amortizationTarget.sourceUrl,
      },
    ];
  });

  private readonly currencyFormat = computed(
    () =>
      new Intl.NumberFormat(this.translation.locale(), {
        style: 'currency',
        currency: 'CHF',
        maximumFractionDigits: 0,
      }),
  );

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
          this.purchaseApi.compare(input).pipe(
            catchError(() => {
              this.comparison.set(null);
              this.errorMessage.set('comparison.calculationError');
              return EMPTY;
            }),
          ),
        ),
        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe((comparison) => {
        this.errorMessage.set(null);
        this.comparison.set(comparison);
      });

    this.locationChanges
      .pipe(
        switchMap(({ cantonCode, communeBfsNumber }) => {
          const knownCommunes = this.communes();
          return forkJoin({
            communes:
              knownCommunes.length > 0
                ? of(knownCommunes)
                : this.purchaseApi.loadCommunes(cantonCode),
            parameters: this.purchaseApi.loadParameters(cantonCode, communeBfsNumber),
          }).pipe(
            catchError(() => {
              this.comparison.set(null);
              this.errorMessage.set('comparison.parametersError');
              return EMPTY;
            }),
          );
        }),
        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe(({ communes, parameters }) => {
        this.communes.set(communes);
        this.applyParameters(parameters);
        this.loaded.set(true);
      });

    this.purchaseApi.loadCantons().subscribe({
      next: (cantons) => this.cantons.set(cantons),
      error: () => this.errorMessage.set('comparison.parametersError'),
    });

    this.selectCanton(DEFAULT_CANTON_CODE);
  }

  protected selectCanton(cantonCode: string): void {
    this.cantonCode.set(cantonCode);
    this.communes.set([]);
    this.useOfficialNotaryTariff();
    this.selectLocation(null);
  }

  protected selectCommune(rawValue: string): void {
    this.selectLocation(rawValue === '' ? null : Number(rawValue));
  }

  protected cantonName(cantonCode: string): string {
    return this.translation.translate(CANTON_LABELS[cantonCode]);
  }

  protected setAssumption(field: string, percent: number): void {
    this.assumptionPercents.update((percents) => ({ ...percents, [field]: percent }));
  }

  protected selectEtfIndex(code: string): void {
    this.etfIndexCode.set(code);
    const etfAssumption = this.assumptions().find(
      (assumption) => assumption.field === 'etfReturnRate',
    );
    if (etfAssumption) {
      this.setAssumption(etfAssumption.field, etfAssumption.defaultPercent);
    }
  }

  protected typeSurface(rawValue: string): void {
    const surface = Number(rawValue.trim().replace(',', '.'));
    this.surfaceM2.set(Number.isFinite(surface) && surface > 0 ? surface : null);
  }

  protected applySurfaceEstimate(): void {
    const estimate = this.surfaceEstimate();
    const surface = this.surfaceM2();
    if (!estimate || surface === null) {
      return;
    }
    this.price.set(roundTo(surface * estimate.pricePerM2.value, PRICE_ROUNDING));
    this.monthlyRent.set(roundTo(surface * estimate.rentPerM2.value, RENT_ROUNDING));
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
      return (
        this.analysis()?.costLines.find((line) => line.code === factor.code)?.sourceUrl ?? null
      );
    }
    return factor.sourceUrl;
  }

  protected isSectionOpen(section: CollapsibleSection): boolean {
    if (section === 'rules') {
      return !this.isCompact() || this.openSections().rules;
    }
    return this.openSections()[section];
  }

  protected scrollToResult(): void {
    this.resultCard().nativeElement.scrollIntoView({ behavior: 'smooth', block: 'start' });
  }

  protected toggleSection(section: CollapsibleSection): void {
    this.openSections.update((sections) => ({ ...sections, [section]: !sections[section] }));
  }

  protected costAmount(code: string): number {
    return this.analysis()?.costLines.find((line) => line.code === code)?.amount ?? 0;
  }

  protected formatCurrency(amount: number): string {
    return this.currencyFormat().format(amount);
  }

  protected formatRentPerM2(amount: number): string {
    return new Intl.NumberFormat(this.translation.locale(), {
      style: 'currency',
      currency: 'CHF',
      minimumFractionDigits: 2,
      maximumFractionDigits: 2,
    }).format(amount);
  }

  protected formatRate(percent: number | null): string {
    if (percent === null) {
      return '';
    }
    return new Intl.NumberFormat(this.translation.locale(), { maximumFractionDigits: 4 }).format(
      percent,
    );
  }

  protected formatCheckValue(code: string, value: number): string {
    return code === 'INCOME_RATIO' ? this.formatPercent(value) : this.formatCurrency(value);
  }

  private formatPercent(fraction: number): string {
    return new Intl.NumberFormat(this.translation.locale(), {
      style: 'percent',
      maximumFractionDigits: 1,
    }).format(fraction);
  }

  private formatFraction(fraction: number): string {
    const knownFractions: Record<string, TranslationKey> = {
      '0.666667': 'rules.twoThirds',
      '0.5': 'rules.half',
    };
    const fractionKey = knownFractions[fraction.toString()];
    return fractionKey ? this.translation.translate(fractionKey) : this.formatPercent(fraction);
  }

  private updateCostFactor(code: string, changes: Partial<CostFactorState>): void {
    this.costFactors.update((factors) =>
      factors.map((factor) => (factor.code === code ? { ...factor, ...changes } : factor)),
    );
  }

  // Inputs stay frozen until the new rates arrive, so a canton is never combined with the rates of another one.
  private selectLocation(communeBfsNumber: number | null): void {
    this.communeBfsNumber.set(communeBfsNumber);
    this.loaded.set(false);
    this.locationChanges.next({ cantonCode: this.cantonCode(), communeBfsNumber });
  }

  private applyParameters(parameters: Parameter[]): void {
    const parametersByCode = new Map(parameters.map((parameter) => [parameter.code, parameter]));
    this.parametersByCode.set(parametersByCode);
    const defaultPercents = Object.fromEntries(
      this.assumptions().map((assumption) => [assumption.field, assumption.defaultPercent]),
    );
    this.assumptionPercents.update((percents) => ({ ...defaultPercents, ...percents }));
    const previousFactors = this.costFactors();
    this.costFactors.set(
      COST_FACTOR_DEFINITIONS.flatMap((definition) => {
        const isRelief = definition.code === PRIMARY_RESIDENCE_RELIEF_CODE;
        const parameter = parametersByCode.get(
          isRelief ? 'PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION' : definition.code,
        );
        if (!parameter && definition.code !== NOTARY_FEE_CODE) {
          return [];
        }
        const previousFactor = previousFactors.find((factor) => factor.code === definition.code);
        return [
          {
            ...definition,
            enabled: previousFactor?.enabled ?? true,
            percent: parameter && !isRelief ? toPercent(parameter.value) : null,
            sourceUrl: parameter?.sourceUrl ?? null,
          },
        ];
      }),
    );
  }

  private buildInput(): ComparisonInput {
    const percents = this.assumptionPercents();
    const fractionOf = (field: keyof ComparisonAssumptions): number =>
      toFraction(percents[field] ?? null) ?? NaN;
    return {
      purchase: this.buildPurchaseInput(),
      monthlyRent: this.monthlyRent(),
      monthlyBudget: this.monthlyBudget(),
      horizonYears: this.horizonYears(),
      assumptions: {
        mortgageInterestRate: fractionOf('mortgageInterestRate'),
        homeGrowthRate: fractionOf('homeGrowthRate'),
        rentGrowthRate: fractionOf('rentGrowthRate'),
        etfReturnRate: fractionOf('etfReturnRate'),
        pillar2InterestRate: fractionOf('pillar2InterestRate'),
        maintenanceRate: fractionOf('maintenanceRate'),
      },
    };
  }

  private buildPurchaseInput(): PurchaseInput {
    const parametersByCode = this.parametersByCode();
    const valueOf = (code: string): number => parametersByCode.get(code)?.value ?? NaN;
    const bankRules: BankRules = {
      minOwnFundsRate: valueOf('MIN_OWN_FUNDS_RATE'),
      minHardEquityRate: valueOf('MIN_HARD_EQUITY_RATE'),
      amortizationTargetLtv: valueOf('AMORTIZATION_TARGET_LTV'),
      amortizationYears: valueOf('AMORTIZATION_YEARS'),
      notionalInterestRate: valueOf('NOTIONAL_INTEREST_RATE'),
      maintenanceRate: valueOf('MAINTENANCE_RATE'),
      maxIncomeRatio: valueOf('MAX_INCOME_RATIO'),
    };
    return {
      cantonCode: this.cantonCode(),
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

function roundTo(amount: number, step: number): number {
  return Math.round(amount / step) * step;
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
