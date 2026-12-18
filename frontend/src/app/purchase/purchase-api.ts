import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Parameter {
  code: string;
  value: number;
  unit: 'RATE' | 'YEARS' | 'CHF';
  sourceUrl: string;
  sourceKind: 'OFFICIAL' | 'PRIVATE';
}

export interface FeeScale {
  code: string;
  sourceUrl: string;
}

export interface Canton {
  code: string;
  name: string;
}

export interface CostFactor {
  code: string;
  enabled: boolean;
  rate: number | null;
  amount: number | null;
}

export interface BankRules {
  minOwnFundsRate: number;
  minHardEquityRate: number;
  amortizationTargetLtv: number;
  amortizationYears: number;
  notionalInterestRate: number;
  maintenanceRate: number;
  maxIncomeRatio: number;
}

export interface PurchaseInput {
  cantonCode: string;
  price: number;
  ownFunds: number;
  pillar2Funds: number;
  grossAnnualIncome: number;
  costFactors: CostFactor[];
  bankRules: BankRules;
}

export interface CostLine {
  code: string;
  amount: number;
  sourceUrl: string | null;
}

export interface AffordabilityCheck {
  code: 'OWN_FUNDS' | 'HARD_EQUITY' | 'INCOME_RATIO';
  required: number;
  actual: number;
  passed: boolean;
}

export interface PurchaseAnalysis {
  costLines: CostLine[];
  totalCosts: number;
  mortgage: number;
  annualAmortization: number;
  annualTheoreticalCost: number;
  checks: AffordabilityCheck[];
  affordable: boolean;
}

export interface ComparisonAssumptions {
  mortgageInterestRate: number;
  homeGrowthRate: number;
  rentGrowthRate: number;
  etfReturnRate: number;
  pillar2InterestRate: number;
  maintenanceRate: number;
}

export interface ComparisonInput {
  purchase: PurchaseInput;
  monthlyRent: number;
  monthlyBudget: number;
  horizonYears: number;
  assumptions: ComparisonAssumptions;
}

export interface ComparisonYear {
  year: number;
  buyerNetWorth: number;
  renterNetWorth: number;
  renterPortfolio: number;
  buyerPortfolio: number;
  buyerAnnualCost: number;
  renterAnnualRent: number;
  buyerMonthlySavings: number;
  renterMonthlySavings: number;
}

export interface ComparisonResponse {
  purchase: PurchaseAnalysis;
  years: ComparisonYear[];
  crossingYear: number | null;
}

@Injectable({ providedIn: 'root' })
export class PurchaseApi {
  private readonly http = inject(HttpClient);

  loadCantons(): Observable<Canton[]> {
    return this.http.get<Canton[]>('/api/cantons');
  }

  loadParameters(cantonCode: string): Observable<Parameter[]> {
    return this.http.get<Parameter[]>('/api/parameters', { params: { canton: cantonCode } });
  }

  loadFeeScales(cantonCode: string): Observable<FeeScale[]> {
    return this.http.get<FeeScale[]>('/api/fee-scales', { params: { canton: cantonCode } });
  }

  compare(input: ComparisonInput): Observable<ComparisonResponse> {
    return this.http.post<ComparisonResponse>('/api/comparison', input);
  }
}
