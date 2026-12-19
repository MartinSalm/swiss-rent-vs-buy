import { Component, computed, DestroyRef, effect, inject, OnInit, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { RouterLink } from '@angular/router';
import { catchError, debounceTime, EMPTY, Subject, switchMap } from 'rxjs';
import { InvestmentApi, InvestmentProjectionInput, InvestmentYear } from './investment-api';
import { InvestmentChart } from './investment-chart';
import { AmountSlider } from '../purchase/amount-slider';
import { Parameter, PurchaseApi } from '../purchase/purchase-api';
import {
  ASSUMPTION_DEFINITIONS,
  DEFAULT_CANTON_CODE,
  ETF_INDEX_OPTIONS,
} from '../purchase/parameter-labels';
import { TranslatePipe } from '../i18n/translate.pipe';
import { TranslationKey } from '../i18n/translations';
import { TranslationService } from '../i18n/translation.service';

const PROJECTION_DEBOUNCE_MS = 300;
const INITIAL_AMOUNT = 10_000;
const MONTHLY_CONTRIBUTION = 500;
const HORIZON_YEARS = 25;
const MAX_INITIAL_AMOUNT = 500_000;
const MAX_MONTHLY_CONTRIBUTION = 5_000;
const MAX_HORIZON_YEARS = 50;
const RATE_DECIMALS = 8;

@Component({
  selector: 'app-investment-page',
  imports: [AmountSlider, InvestmentChart, RouterLink, TranslatePipe],
  templateUrl: './investment-page.html',
  styleUrl: './investment-page.scss',
})
export class InvestmentPage implements OnInit {
  private readonly investmentApi = inject(InvestmentApi);
  private readonly purchaseApi = inject(PurchaseApi);
  private readonly translation = inject(TranslationService);
  private readonly destroyRef = inject(DestroyRef);
  private readonly inputChanges = new Subject<InvestmentProjectionInput>();

  protected readonly language = this.translation.language;
  protected readonly maxInitialAmount = MAX_INITIAL_AMOUNT;
  protected readonly maxMonthlyContribution = MAX_MONTHLY_CONTRIBUTION;
  protected readonly maxHorizonYears = MAX_HORIZON_YEARS;
  protected readonly indexOptions = ETF_INDEX_OPTIONS;
  protected readonly returnBounds = ASSUMPTION_DEFINITIONS.find(
    (definition) => definition.field === 'etfReturnRate',
  )!;

  protected readonly initialAmount = signal(INITIAL_AMOUNT);
  protected readonly monthlyContribution = signal(MONTHLY_CONTRIBUTION);
  protected readonly horizonYears = signal(HORIZON_YEARS);
  protected readonly indexCode = signal(ETF_INDEX_OPTIONS[0].code);
  protected readonly returnPercent = signal<number | null>(null);
  protected readonly parameters = signal<Parameter[]>([]);
  protected readonly projection = signal<InvestmentYear[] | null>(null);
  protected readonly errorMessage = signal<TranslationKey | null>(null);

  protected readonly selectedIndex = computed(() =>
    ETF_INDEX_OPTIONS.find((option) => option.code === this.indexCode())!,
  );
  protected readonly selectedRateParameter = computed(() =>
    this.parameters().find((parameter) => parameter.code === this.indexCode()),
  );
  protected readonly returnOutOfRange = computed(() => {
    const returnPercent = this.returnPercent();
    return (
      returnPercent !== null &&
      (returnPercent < this.returnBounds.min || returnPercent > this.returnBounds.max)
    );
  });
  protected readonly finalYear = computed(() => this.projection()?.at(-1) ?? null);

  private readonly currencyFormat = computed(
    () =>
      new Intl.NumberFormat(this.translation.locale(), {
        style: 'currency',
        currency: 'CHF',
        maximumFractionDigits: 0,
      }),
  );

  private readonly signedCurrencyFormat = computed(
    () =>
      new Intl.NumberFormat(this.translation.locale(), {
        style: 'currency',
        currency: 'CHF',
        maximumFractionDigits: 0,
        signDisplay: 'exceptZero',
      }),
  );

  constructor() {
    effect(() => {
      const returnPercent = this.returnPercent();
      if (returnPercent === null) {
        return;
      }
      if (this.returnOutOfRange()) {
        this.projection.set(null);
        return;
      }
      this.inputChanges.next({
        initialAmount: this.initialAmount(),
        monthlyContribution: this.monthlyContribution(),
        years: this.horizonYears(),
        annualReturnRate: Number((returnPercent / 100).toFixed(RATE_DECIMALS)),
      });
    });
  }

  ngOnInit(): void {
    this.inputChanges
      .pipe(
        debounceTime(PROJECTION_DEBOUNCE_MS),
        switchMap((input) =>
          this.investmentApi.project(input).pipe(
            catchError(() => {
              this.projection.set(null);
              this.errorMessage.set('invest.error');
              return EMPTY;
            }),
          ),
        ),
        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe((projection) => {
        this.errorMessage.set(null);
        this.projection.set(projection.years);
      });

    this.purchaseApi.loadParameters(DEFAULT_CANTON_CODE).subscribe({
      next: (parameters) => {
        this.parameters.set(parameters);
        this.applyIndexRate();
      },
      error: () => this.errorMessage.set('comparison.parametersError'),
    });
  }

  protected selectIndex(code: string): void {
    this.indexCode.set(code);
    this.applyIndexRate();
  }

  protected formatAmount(amount: number): string {
    return this.currencyFormat().format(amount);
  }

  protected formatDifference(amount: number): string {
    return this.signedCurrencyFormat().format(amount);
  }

  private applyIndexRate(): void {
    const rateParameter = this.selectedRateParameter();
    if (rateParameter) {
      this.returnPercent.set(Number((rateParameter.value * 100).toFixed(2)));
    } else {
      this.errorMessage.set('comparison.parametersError');
    }
  }
}
