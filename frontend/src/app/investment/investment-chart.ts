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
  ChartOptions,
  Legend,
  LinearScale,
  LineController,
  LineElement,
  PointElement,
  Tooltip,
} from 'chart.js';
import { InvestmentYear } from './investment-api';
import { TranslatePipe } from '../i18n/translate.pipe';
import { TranslationService } from '../i18n/translation.service';

Chart.register(
  LineController,
  LineElement,
  PointElement,
  LinearScale,
  CategoryScale,
  Tooltip,
  Legend,
);

@Component({
  selector: 'app-investment-chart',
  imports: [TranslatePipe],
  template: `<div class="chart">
    <canvas #canvas [attr.aria-label]="'invest.chartAriaLabel' | translate"></canvas>
  </div>`,
  styles: `
    .chart {
      position: relative;
      height: 320px;
    }
  `,
})
export class InvestmentChart {
  readonly years = input.required<InvestmentYear[]>();

  private readonly translation = inject(TranslationService);
  private readonly canvas = viewChild.required<ElementRef<HTMLCanvasElement>>('canvas');
  private chart: Chart<'line'> | null = null;

  constructor() {
    inject(DestroyRef).onDestroy(() => this.chart?.destroy());
    afterRenderEffect(() => this.render(this.years(), this.translation.locale()));
  }

  private render(years: InvestmentYear[], locale: string): void {
    const translate = this.translation.translate.bind(this.translation);
    const currencyFormat = new Intl.NumberFormat(locale, {
      style: 'currency',
      currency: 'CHF',
      maximumFractionDigits: 0,
    });
    const styles = getComputedStyle(this.canvas().nativeElement);
    const investedColor = styles.getPropertyValue('--primary').trim();
    const cashColor = styles.getPropertyValue('--rent').trim();
    const textColor = styles.getPropertyValue('--muted').trim();
    const gridColor = styles.getPropertyValue('--border').trim();
    const labels = years.map((year) => String(year.year));
    const datasets = [
      {
        label: translate('invest.chartInvested'),
        data: years.map((year) => year.invested),
        borderColor: investedColor,
        backgroundColor: investedColor,
        order: 1,
      },
      {
        label: translate('invest.chartCash'),
        data: years.map((year) => year.contributed),
        borderColor: cashColor,
        backgroundColor: cashColor,
        borderDash: [6, 4],
        order: 0,
      },
    ];
    const options: ChartOptions<'line'> = {
      maintainAspectRatio: false,
      interaction: { mode: 'index', intersect: false },
      scales: {
        x: {
          title: { display: true, text: translate('chart.years'), color: textColor },
          ticks: { color: textColor },
          grid: { color: gridColor },
        },
        y: {
          ticks: { color: textColor, callback: (value) => currencyFormat.format(Number(value)) },
          grid: { color: gridColor },
        },
      },
      plugins: {
        legend: {
          labels: {
            color: textColor,
            sort: (first, second) => (first.datasetIndex ?? 0) - (second.datasetIndex ?? 0),
          },
        },
        tooltip: {
          callbacks: {
            title: (items) => translate('chart.yearTooltip', { year: items[0].label }),
            label: (item) =>
              translate('chart.seriesTooltip', {
                series: item.dataset.label ?? '',
                amount: currencyFormat.format(Number(item.raw)),
              }),
          },
        },
      },
    };
    if (this.chart) {
      this.chart.data.labels = labels;
      this.chart.data.datasets.forEach((dataset, index) => {
        dataset.label = datasets[index].label;
        dataset.data = datasets[index].data;
        dataset.borderColor = datasets[index].borderColor;
        dataset.backgroundColor = datasets[index].backgroundColor;
      });
      this.chart.options = options;
      this.chart.update();
      return;
    }
    this.chart = new Chart(this.canvas().nativeElement, {
      type: 'line',
      data: {
        labels,
        datasets: datasets.map((dataset) => ({ ...dataset, pointRadius: 0, borderWidth: 2.5 })),
      },
      options,
    });
  }
}
