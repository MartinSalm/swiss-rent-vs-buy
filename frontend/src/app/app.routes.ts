import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./purchase/purchase-form').then((module) => module.PurchaseForm),
  },
  {
    path: 'invest',
    loadComponent: () =>
      import('./investment/investment-page').then((module) => module.InvestmentPage),
  },
  { path: '**', redirectTo: '' },
];
