import { Component, inject, isDevMode, OnInit, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { ThemeToggle } from './theme-toggle';
import { TranslationKey } from './i18n/translations';
import { LanguageSelect } from './i18n/language-select';
import { TranslationService } from './i18n/translation.service';
import { TranslatePipe } from './i18n/translate.pipe';

type BackendStatus = 'checking' | 'up' | 'down';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive, ThemeToggle, LanguageSelect, TranslatePipe],
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App implements OnInit {
  private readonly http = inject(HttpClient);

  protected readonly language = inject(TranslationService).language;
  protected readonly showBackendStatus = isDevMode();
  protected readonly backendStatus = signal<BackendStatus>('checking');
  protected readonly statusLabels: Record<BackendStatus, TranslationKey> = {
    checking: 'status.checking',
    up: 'status.up',
    down: 'status.down',
  };
  protected readonly heroPhoto = {
    author: 'Oksana Bürki',
    pageUrl: 'https://unsplash.com/photos/e96eyFowT50',
  };

  ngOnInit(): void {
    if (!this.showBackendStatus) {
      return;
    }
    this.http.get<{ status: string }>('/actuator/health').subscribe({
      next: (health) => this.backendStatus.set(health.status === 'UP' ? 'up' : 'down'),
      error: () => this.backendStatus.set('down'),
    });
  }
}
