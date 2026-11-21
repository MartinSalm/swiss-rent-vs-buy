import { Component, inject, OnInit, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { PurchaseForm } from './purchase/purchase-form';
import { ThemeToggle } from './theme-toggle';

type BackendStatus = 'checking' | 'up' | 'down';

@Component({
  selector: 'app-root',
  imports: [PurchaseForm, ThemeToggle],
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App implements OnInit {
  private readonly http = inject(HttpClient);

  protected readonly backendStatus = signal<BackendStatus>('checking');
  protected readonly statusLabels: Record<BackendStatus, string> = {
    checking: 'vérification…',
    up: 'disponible',
    down: 'indisponible',
  };

  ngOnInit(): void {
    this.http.get<{ status: string }>('/actuator/health').subscribe({
      next: (health) => this.backendStatus.set(health.status === 'UP' ? 'up' : 'down'),
      error: () => this.backendStatus.set('down'),
    });
  }
}
