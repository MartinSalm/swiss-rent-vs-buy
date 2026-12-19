import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Routes, UrlSegment } from '@angular/router';
import {
  isLanguage,
  Language,
  preferredLanguage,
  TranslationService,
} from './i18n/translation.service';
import { PageMetadata } from './page-metadata.strategy';

const CALCULATOR_METADATA: PageMetadata = {
  path: '',
  titleKey: 'meta.calculator.title',
  descriptionKey: 'meta.calculator.description',
};
const INVEST_METADATA: PageMetadata = {
  path: '/invest',
  titleKey: 'meta.invest.title',
  descriptionKey: 'meta.invest.description',
};

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: () => `/${preferredLanguage()}` },
  { path: 'invest', redirectTo: () => `/${preferredLanguage()}/invest` },
  {
    path: ':language',
    canMatch: [(_route: unknown, segments: UrlSegment[]) => isLanguage(segments[0]?.path ?? null)],
    canActivate: [
      (route: ActivatedRouteSnapshot) => {
        inject(TranslationService).language.set(route.params['language'] as Language);
        return true;
      },
    ],
    children: [
      {
        path: '',
        pathMatch: 'full',
        data: { metadata: CALCULATOR_METADATA },
        loadComponent: () =>
          import('./purchase/purchase-form').then((module) => module.PurchaseForm),
      },
      {
        path: 'invest',
        data: { metadata: INVEST_METADATA },
        loadComponent: () =>
          import('./investment/investment-page').then((module) => module.InvestmentPage),
      },
    ],
  },
  { path: '**', redirectTo: () => `/${preferredLanguage()}` },
];
