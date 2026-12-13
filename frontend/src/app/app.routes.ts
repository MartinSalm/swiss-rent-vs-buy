import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./purchase/purchase-form').then((module) => module.PurchaseForm),
  },
  { path: '**', redirectTo: '' },
];
