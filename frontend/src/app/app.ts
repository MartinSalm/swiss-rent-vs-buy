import { Component, inject, OnInit, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

type BackendStatus = 'checking' | 'up' | 'down';

@Component({
  selector: 'app-root',
  styleUrl: './app.scss',
  templateUrl: './app.html',
})
export class App implements OnInit {
  private readonly http = inject(HttpClient);

  protected readonly backendStatus = signal<BackendStatus>('checking');

  ngOnInit(): void {
    this.http.get<{ status: string }>('/actuator/health').subscribe({
      next: (health) => this.backendStatus.set(health.status === 'UP' ? 'up' : 'down'),
      error: () => this.backendStatus.set('down'),
    });
  }
}
