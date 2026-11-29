import {
  afterRenderEffect,
  Component,
  DestroyRef,
  ElementRef,
  inject,
  input,
  viewChild,
} from '@angular/core';
import {
  CategoryScale,
  Chart,
  Legend,
  LinearScale,
  LineController,
  LineElement,
  PointElement,
  Tooltip,
} from 'chart.js';
import { ComparisonYear } from './purchase-api';

Chart.register(LineController, LineElement, PointElement, LinearScale, CategoryScale, Tooltip, Legend);

@Component({
  selector: 'app-comparison-chart',
  template: `<div class="chart"><canvas #canvas aria-label="Patrimoine au fil des années"></canvas></div>`,
  styles: `
    .chart {
      position: relative;
      height: 320px;
    }
  `,
})
export class ComparisonChart {
  readonly years = input.required<ComparisonYear[]>();

  private readonly canvas = viewChild.required<ElementRef<HTMLCanvasElement>>('canvas');
  private readonly currencyFormat = new Intl.NumberFormat('fr-CH', {
    style: 'currency',
    currency: 'CHF',
    maximumFractionDigits: 0,
  });
  private chart: Chart<'line'> | null = null;

  constructor() {
    inject(DestroyRef).onDestroy(() => this.chart?.destroy());
    afterRenderEffect(() => this.render(this.years()));
  }

  private render(years: ComparisonYear[]): void {
    const styles = getComputedStyle(this.canvas().nativeElement);
    const buyColor = styles.getPropertyValue('--primary').trim();
    const rentColor = styles.getPropertyValue('--rent').trim();
    const textColor = styles.getPropertyValue('--muted').trim();
    const gridColor = styles.getPropertyValue('--border').trim();
    const labels = years.map((year) => String(year.year));
    const datasets = [
      { label: 'Acheter', data: years.map((year) => year.buyerNetWorth), borderColor: buyColor, backgroundColor: buyColor },
      { label: 'Louer et placer', data: years.map((year) => year.renterNetWorth), borderColor: rentColor, backgroundColor: rentColor },
    ];
    if (this.chart) {
      this.chart.data.labels = labels;
      this.chart.data.datasets.forEach((dataset, index) => {
        dataset.data = datasets[index].data;
        dataset.borderColor = datasets[index].borderColor;
        dataset.backgroundColor = datasets[index].backgroundColor;
      });
      this.chart.update();
      return;
    }
    this.chart = new Chart(this.canvas().nativeElement, {
      type: 'line',
      data: { labels, datasets: datasets.map((dataset) => ({ ...dataset, pointRadius: 0, borderWidth: 2.5 })) },
      options: {
        maintainAspectRatio: false,
        interaction: { mode: 'index', intersect: false },
        scales: {
          x: {
            title: { display: true, text: 'Années', color: textColor },
            ticks: { color: textColor },
            grid: { color: gridColor },
          },
          y: {
            ticks: { color: textColor, callback: (value) => this.currencyFormat.format(Number(value)) },
            grid: { color: gridColor },
          },
        },
        plugins: {
          legend: { labels: { color: textColor } },
          tooltip: {
            callbacks: {
              title: (items) => `Année ${items[0].label}`,
              label: (item) => `${item.dataset.label} : ${this.currencyFormat.format(Number(item.raw))}`,
            },
          },
        },
      },
    });
  }
}
