import { isPlatformBrowser } from '@angular/common';
import { afterRenderEffect, Component, inject, PLATFORM_ID, signal } from '@angular/core';
import { TranslatePipe } from './i18n/translate.pipe';

type Theme = 'light' | 'dark';

const STORAGE_KEY = 'theme';

@Component({
  selector: 'app-theme-toggle',
  imports: [TranslatePipe],
  template: `
    <button
      type="button"
      (click)="toggle()"
      [attr.aria-label]="(theme() === 'dark' ? 'theme.toLight' : 'theme.toDark') | translate"
    >
      {{ (theme() === 'dark' ? 'theme.light' : 'theme.dark') | translate }}
    </button>
  `,
  styles: `
    button {
      padding: 6px 12px;
      border: 1px solid var(--border);
      border-radius: 999px;
      background: var(--surface);
      color: var(--text);
      font: inherit;
      font-size: 0.85rem;
      cursor: pointer;
    }

    button:hover {
      border-color: var(--primary);
    }
  `,
})
export class ThemeToggle {
  protected readonly theme = signal<Theme>(
    isPlatformBrowser(inject(PLATFORM_ID)) ? initialTheme() : 'light',
  );

  constructor() {
    afterRenderEffect(() => {
      document.documentElement.dataset['theme'] = this.theme();
    });
  }

  protected toggle(): void {
    const nextTheme: Theme = this.theme() === 'dark' ? 'light' : 'dark';
    this.theme.set(nextTheme);
    try {
      localStorage.setItem(STORAGE_KEY, nextTheme);
    } catch {
      // Storage can be unavailable (private mode); the choice then lasts for the session only.
    }
  }
}

function initialTheme(): Theme {
  try {
    const storedTheme = localStorage.getItem(STORAGE_KEY);
    if (storedTheme === 'light' || storedTheme === 'dark') {
      return storedTheme;
    }
  } catch {
    // Storage unavailable: fall back to the system preference.
  }
  return window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
}
