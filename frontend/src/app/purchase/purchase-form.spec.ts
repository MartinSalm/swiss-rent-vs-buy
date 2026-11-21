import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { PurchaseForm } from './purchase-form';
import { Parameter, PurchaseAnalysis, PurchaseInput } from './purchase-api';

const SOURCE = 'https://example.test';

const VAUD_PARAMETERS: Parameter[] = [
  { code: 'TRANSFER_TAX_CANTONAL_RATE', value: 0.022, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'TRANSFER_TAX_COMMUNAL_RATE', value: 0.011, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'LAND_REGISTRY_FEE_RATE', value: 0.0015, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'MORTGAGE_NOTE_FEE_RATE', value: 0.0015, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'MIN_OWN_FUNDS_RATE', value: 0.2, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'MIN_HARD_EQUITY_RATE', value: 0.1, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'AMORTIZATION_TARGET_LTV', value: 0.666667, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'AMORTIZATION_YEARS', value: 15, unit: 'YEARS', sourceUrl: SOURCE },
  { code: 'NOTIONAL_INTEREST_RATE', value: 0.05, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'MAINTENANCE_RATE', value: 0.008, unit: 'RATE', sourceUrl: SOURCE },
  { code: 'MAX_INCOME_RATIO', value: 0.33, unit: 'RATE', sourceUrl: SOURCE },
];

const AFFORDABLE_ANALYSIS: PurchaseAnalysis = {
  costLines: [
    { code: 'TRANSFER_TAX_CANTONAL_RATE', amount: 22000 },
    { code: 'TRANSFER_TAX_COMMUNAL_RATE', amount: 11000 },
    { code: 'LAND_REGISTRY_FEE_RATE', amount: 1500 },
    { code: 'MORTGAGE_NOTE_FEE_RATE', amount: 1125 },
    { code: 'NOTARY_FEE_RATE', amount: 0 },
  ],
  totalCosts: 35625,
  mortgage: 750000,
  annualAmortization: 5556,
  annualTheoreticalCost: 51056,
  checks: [
    { code: 'OWN_FUNDS', required: 235625, actual: 250000, passed: true },
    { code: 'HARD_EQUITY', required: 100000, actual: 200000, passed: true },
    { code: 'INCOME_RATIO', required: 0.33, actual: 0.2553, passed: true },
  ],
  affordable: true,
};

describe('PurchaseForm', () => {
  let httpMock: HttpTestingController;

  beforeEach(async () => {
    vi.useFakeTimers();
    await TestBed.configureTestingModule({
      imports: [PurchaseForm],
      providers: [provideHttpClient(), provideHttpClientTesting()],
    }).compileComponents();
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
    vi.useRealTimers();
  });

  async function renderWithDefaults(): Promise<HTMLElement> {
    const fixture = TestBed.createComponent(PurchaseForm);
    fixture.detectChanges();
    httpMock.expectOne('/api/parameters?canton=VD').flush(VAUD_PARAMETERS);
    fixture.detectChanges();
    await fixture.whenStable();
    return fixture.nativeElement as HTMLElement;
  }

  function costRow(page: HTMLElement, code: string): HTMLElement {
    return page.querySelector(`[data-code="${code}"]`) as HTMLElement;
  }

  it('shows one line per cost factor with defaults in percent', async () => {
    const page = await renderWithDefaults();
    vi.advanceTimersByTime(300);
    httpMock.expectOne('/api/purchase-analysis');

    const cantonalRow = costRow(page, 'TRANSFER_TAX_CANTONAL_RATE');
    expect(cantonalRow.textContent).toContain('Droit de mutation cantonal');
    expect((cantonalRow.querySelector('input[type=checkbox]') as HTMLInputElement).checked).toBe(
      true,
    );
    expect((cantonalRow.querySelector('input[type=number]') as HTMLInputElement).value).toBe('2.2');

    const notaryRow = costRow(page, 'NOTARY_FEE_RATE');
    expect((notaryRow.querySelector('input[type=checkbox]') as HTMLInputElement).checked).toBe(
      false,
    );
    expect((notaryRow.querySelector('input[type=number]') as HTMLInputElement).value).toBe('');
  });

  it('posts rates as fractions after the debounce', async () => {
    await renderWithDefaults();
    httpMock.expectNone('/api/purchase-analysis');

    vi.advanceTimersByTime(300);
    const request = httpMock.expectOne('/api/purchase-analysis');
    const body = request.request.body as PurchaseInput;

    expect(body.costFactors.find((factor) => factor.code === 'TRANSFER_TAX_CANTONAL_RATE')).toEqual(
      {
        code: 'TRANSFER_TAX_CANTONAL_RATE',
        enabled: true,
        rate: 0.022,
      },
    );
    expect(body.costFactors.find((factor) => factor.code === 'NOTARY_FEE_RATE')).toEqual({
      code: 'NOTARY_FEE_RATE',
      enabled: false,
      rate: null,
    });
    expect(body.bankRules.maintenanceRate).toBe(0.008);
    expect(body.bankRules.amortizationYears).toBe(15);
  });

  it('renders the verdict and amounts in Swiss French format', async () => {
    const fixture = TestBed.createComponent(PurchaseForm);
    fixture.detectChanges();
    httpMock.expectOne('/api/parameters?canton=VD').flush(VAUD_PARAMETERS);
    vi.advanceTimersByTime(300);
    httpMock.expectOne('/api/purchase-analysis').flush(AFFORDABLE_ANALYSIS);
    fixture.detectChanges();
    await fixture.whenStable();
    const page = fixture.nativeElement as HTMLElement;

    expect(page.querySelector('.verdict')?.textContent).toContain('Achat finançable');
    expect(page.querySelector('.total-costs')?.textContent).toContain(
      new Intl.NumberFormat('fr-CH', {
        style: 'currency',
        currency: 'CHF',
        maximumFractionDigits: 0,
      }).format(35625),
    );
  });

  it('renders the negative verdict when a check fails', async () => {
    const fixture = TestBed.createComponent(PurchaseForm);
    fixture.detectChanges();
    httpMock.expectOne('/api/parameters?canton=VD').flush(VAUD_PARAMETERS);
    vi.advanceTimersByTime(300);
    httpMock
      .expectOne('/api/purchase-analysis')
      .flush({ ...AFFORDABLE_ANALYSIS, affordable: false });
    fixture.detectChanges();
    await fixture.whenStable();

    expect((fixture.nativeElement as HTMLElement).querySelector('.verdict')?.textContent).toContain(
      'Achat non finançable',
    );
  });
});
