import { Component, inject } from '@angular/core';
import { TranslatePipe } from './translate.pipe';
import { LANGUAGES, TranslationService } from './translation.service';

@Component({
  selector: 'app-language-select',
  imports: [TranslatePipe],
  template: `
    <select
      [attr.aria-label]="'language.label' | translate"
      [value]="translation.language()"
      (change)="translation.setLanguage($any($event.target).value)"
    >
      @for (language of languages; track language.code) {
        <option [value]="language.code" [selected]="language.code === translation.language()">
          {{ language.name }}
        </option>
      }
    </select>
  `,
  styles: `
    select {
      padding: 6px 12px;
      border: 1px solid var(--border);
      border-radius: 999px;
      background: var(--surface);
      color: var(--text);
      font: inherit;
      font-size: 0.85rem;
      cursor: pointer;
    }

    select:hover {
      border-color: var(--primary);
    }

    select,
    select::picker(select) {
      appearance: base-select;
    }

    select::picker(select) {
      margin-top: 6px;
      padding: 4px;
      border: 1px solid var(--border);
      border-radius: 12px;
      background: var(--surface);
      box-shadow: 0 6px 20px rgb(0 0 0 / 15%);
    }

    option {
      padding: 6px 12px;
      border-radius: 8px;
      color: var(--text);
      cursor: pointer;
    }

    option:hover,
    option:focus-visible {
      background: var(--primary-soft);
    }

    option:checked {
      color: var(--primary);
      font-weight: 600;
    }

    option::checkmark {
      display: none;
    }
  `,
})
export class LanguageSelect {
  protected readonly translation = inject(TranslationService);
  protected readonly languages = LANGUAGES;
}
