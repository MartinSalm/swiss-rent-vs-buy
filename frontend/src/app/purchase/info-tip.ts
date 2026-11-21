import { Component, input } from '@angular/core';

@Component({
  selector: 'app-info-tip',
  template: `<span class="info" tabindex="0" role="note" [attr.aria-label]="text()">
    ?<span class="bubble">{{ text() }}</span>
  </span>`,
  styles: `
    .info {
      position: relative;
      display: inline-grid;
      place-items: center;
      width: 18px;
      height: 18px;
      margin-left: 6px;
      border-radius: 50%;
      background: var(--chip);
      color: var(--muted);
      font-size: 0.7rem;
      font-weight: 700;
      cursor: help;
      vertical-align: middle;
    }

    .bubble {
      display: none;
      position: absolute;
      bottom: calc(100% + 8px);
      left: 50%;
      transform: translateX(-50%);
      width: min(260px, 70vw);
      padding: 10px 12px;
      border-radius: 8px;
      background: var(--text);
      color: var(--bg);
      font-size: 0.8rem;
      font-weight: 400;
      line-height: 1.4;
      text-align: left;
      z-index: 10;
      box-shadow: 0 6px 20px rgb(0 0 0 / 20%);
    }

    .info:hover .bubble,
    .info:focus .bubble {
      display: block;
    }
  `,
})
export class InfoTip {
  readonly text = input.required<string>();
}
