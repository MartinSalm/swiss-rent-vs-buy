import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Parameter {
  code: string;
  value: number;
  unit: 'RATE' | 'YEARS';
  sourceUrl: string;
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

@Injectable({ providedIn: 'root' })
export class PurchaseApi {
  private readonly http = inject(HttpClient);

  loadParameters(cantonCode: string): Observable<Parameter[]> {
    return this.http.get<Parameter[]>(`/api/parameters?canton=${cantonCode}`);
  }

  analyse(input: PurchaseInput): Observable<PurchaseAnalysis> {
    return this.http.post<PurchaseAnalysis>('/api/purchase-analysis', input);
  }
}
