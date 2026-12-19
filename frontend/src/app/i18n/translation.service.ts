import { computed, DOCUMENT, inject, Injectable, signal } from '@angular/core';
import { de } from './de';
import { en } from './en';
import { fr } from './fr';
import { it } from './it';
import { TranslationKey, TranslationParams, Translations } from './translations';

export type Language = 'fr' | 'en' | 'de' | 'it';

export const LANGUAGES: { code: Language; name: string }[] = [
  { code: 'fr', name: 'Français' },
  { code: 'en', name: 'English' },
  { code: 'de', name: 'Deutsch' },
  { code: 'it', name: 'Italiano' },
];

const DICTIONARIES: Record<Language, Translations> = { fr, en, de, it };
const DEFAULT_LANGUAGE: Language = 'fr';
const STORAGE_KEY = 'language';

@Injectable({ providedIn: 'root' })
export class TranslationService {
  readonly language = signal<Language>(initialLanguage(inject(DOCUMENT).location.pathname));
  readonly locale = computed(() => `${this.language()}-CH`);

  rememberLanguage(language: Language): void {
    try {
      localStorage.setItem(STORAGE_KEY, language);
    } catch {
      // Storage can be unavailable (private mode); the language then only comes from the URL.
    }
  }

  translate(key: TranslationKey, params: TranslationParams = {}): string {
    const text = key
      .split('.')
      .reduce<unknown>(
        (node, part) => (node as Record<string, unknown>)[part],
        DICTIONARIES[this.language()],
      ) as string;
    return text.replace(/\{(\w+)\}/g, (placeholder, name: string) =>
      name in params ? String(params[name]) : placeholder,
    );
  }
}

function initialLanguage(pathname: string): Language {
  const pathLanguage = pathname.split('/')[1];
  return isLanguage(pathLanguage) ? pathLanguage : preferredLanguage();
}

export function preferredLanguage(): Language {
  try {
    const storedLanguage = localStorage.getItem(STORAGE_KEY);
    if (isLanguage(storedLanguage)) {
      return storedLanguage;
    }
  } catch {
    // Storage unavailable: fall back to the browser language.
  }
  const browserLanguage = navigator.language.slice(0, 2);
  return isLanguage(browserLanguage) ? browserLanguage : DEFAULT_LANGUAGE;
}

export function isLanguage(value: string | null): value is Language {
  return LANGUAGES.some((language) => language.code === value);
}
