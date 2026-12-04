import { Component, computed, inject, input, model } from '@angular/core';
import { InfoTip } from './info-tip';
import { TranslationService } from '../i18n/translation.service';

@Component({
  selector: 'app-amount-slider',
  imports: [InfoTip],
  template: `
    <div class="head">
      <label [attr.for]="id()">
        {{ label() }}
        @if (hint(); as hintText) {
          <app-info-tip [text]="hintText" />
        }
      </label>
      <span class="field">
        @if (prefix(); as prefixText) {
          <span class="unit">{{ prefixText }}</span>
        }
        <input
          [id]="id()"
          type="text"
          [attr.inputmode]="decimals() > 0 ? 'decimal' : 'numeric'"
          [value]="displayValue()"
          (change)="onTyped($any($event.target).value)"
        />
        @if (suffix(); as suffixText) {
          <span class="unit">{{ suffixText }}</span>
        }
      </span>
    </div>
    <input
      class="range"
      type="range"
      [attr.aria-label]="label()"
      [min]="min()"
      [max]="max()"
      [step]="step()"
      [value]="value()"
      [style.--fill]="fillPercent() + '%'"
      (input)="value.set(+$any($event.target).value)"
    />
    @if (note(); as noteText) {
      <p class="note">{{ noteText }}</p>
    }
  `,
  styleUrl: './amount-slider.scss',
})
export class AmountSlider {
  private readonly translation = inject(TranslationService);

  readonly id = input.required<string>();
  readonly label = input.required<string>();
  readonly hint = input<string>();
  readonly note = input<string>();
  readonly prefix = input<string>();
  readonly suffix = input<string>();
  readonly min = input(0);
  readonly max = input.required<number>();
  readonly step = input(1);
  readonly decimals = input(0);
  readonly value = model.required<number>();

  protected readonly displayValue = computed(() =>
    new Intl.NumberFormat(this.translation.locale(), {
      minimumFractionDigits: this.decimals(),
      maximumFractionDigits: this.decimals(),
    }).format(this.value()),
  );

  protected readonly fillPercent = computed(() => {
    const range = this.max() - this.min();
    if (range <= 0) {
      return 0;
    }
    const clamped = Math.min(Math.max(this.value(), this.min()), this.max());
    return ((clamped - this.min()) / range) * 100;
  });

  protected onTyped(rawValue: string): void {
    const normalized = rawValue
      .replace(/[\s’'’]/g, '')
      .replace('−', '-')
      .replace(',', '.');
    const typedNumber = Number(normalized);
    if (normalized === '' || Number.isNaN(typedNumber) || typedNumber < this.min()) {
      this.value.set(this.value());
      return;
    }
    this.value.set(typedNumber);
  }
}
