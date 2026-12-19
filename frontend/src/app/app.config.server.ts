import { mergeApplicationConfig } from '@angular/core';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideServerRendering, RenderMode, withRoutes } from '@angular/ssr';
import { EMPTY } from 'rxjs';
import { appConfig } from './app.config';
import { LANGUAGES } from './i18n/translation.service';

const languageParams = async () => LANGUAGES.map(({ code }) => ({ language: code }));

export const serverConfig = mergeApplicationConfig(appConfig, {
  providers: [
    // Pages are generated at build time, when no backend is running: API data loads in the browser.
    provideHttpClient(withInterceptors([() => EMPTY])),
    provideServerRendering(
      withRoutes([
        { path: 'invest', renderMode: RenderMode.Client },
        {
          path: ':language',
          renderMode: RenderMode.Prerender,
          getPrerenderParams: languageParams,
        },
        {
          path: ':language/invest',
          renderMode: RenderMode.Prerender,
          getPrerenderParams: languageParams,
        },
        { path: '**', renderMode: RenderMode.Client },
      ]),
    ),
  ],
});
