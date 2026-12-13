import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface InvestmentProjectionInput {
  initialAmount: number;
  monthlyContribution: number;
  years: number;
  annualReturnRate: number;
}

export interface InvestmentYear {
  year: number;
  contributed: number;
  invested: number;
}

export interface InvestmentProjection {
  years: InvestmentYear[];
}

@Injectable({ providedIn: 'root' })
export class InvestmentApi {
  private readonly http = inject(HttpClient);

  project(input: InvestmentProjectionInput): Observable<InvestmentProjection> {
    return this.http.post<InvestmentProjection>('/api/investment/projection', input);
  }
}
