import { inject, Pipe, PipeTransform } from '@angular/core';
import { TranslationService } from './translation.service';
import { TranslationKey, TranslationParams } from './translations';

@Pipe({ name: 'translate', pure: false })
export class TranslatePipe implements PipeTransform {
  private readonly translation = inject(TranslationService);

  transform(key: TranslationKey, params?: TranslationParams): string {
    return this.translation.translate(key, params);
  }
}
