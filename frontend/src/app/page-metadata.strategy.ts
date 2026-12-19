import { DOCUMENT, inject, Injectable } from '@angular/core';
import { Meta, Title } from '@angular/platform-browser';
import { ActivatedRouteSnapshot, RouterStateSnapshot, TitleStrategy } from '@angular/router';
import { LANGUAGES, TranslationService } from './i18n/translation.service';
import { TranslationKey } from './i18n/translations';

const SITE_URL = 'https://rent-or-buy.ch';

export interface PageMetadata {
  path: string;
  titleKey: TranslationKey;
  descriptionKey: TranslationKey;
}

@Injectable()
export class PageMetadataStrategy extends TitleStrategy {
  private readonly document = inject(DOCUMENT);
  private readonly titleService = inject(Title);
  private readonly meta = inject(Meta);
  private readonly translation = inject(TranslationService);

  override updateTitle(snapshot: RouterStateSnapshot): void {
    const metadata = deepestRoute(snapshot.root).data['metadata'] as PageMetadata;
    const language = this.translation.language();
    const title = this.translation.translate(metadata.titleKey);
    const description = this.translation.translate(metadata.descriptionKey);
    const pageUrl = `${SITE_URL}/${language}${metadata.path}`;

    this.document.documentElement.lang = language;
    this.titleService.setTitle(title);
    this.meta.updateTag({ name: 'description', content: description });
    this.meta.updateTag({ property: 'og:title', content: title });
    this.meta.updateTag({ property: 'og:description', content: description });
    this.meta.updateTag({ property: 'og:url', content: pageUrl });

    this.updateLink('link[rel="canonical"]', { rel: 'canonical', href: pageUrl });
    for (const { code } of LANGUAGES) {
      this.updateAlternateLink(code, `${SITE_URL}/${code}${metadata.path}`);
    }
    this.updateAlternateLink('x-default', `${SITE_URL}${metadata.path || '/'}`);
  }

  private updateAlternateLink(hreflang: string, href: string): void {
    this.updateLink(`link[rel="alternate"][hreflang="${hreflang}"]`, {
      rel: 'alternate',
      hreflang,
      href,
    });
  }

  private updateLink(selector: string, attributes: Record<string, string>): void {
    let link = this.document.head.querySelector(selector);
    if (!link) {
      link = this.document.createElement('link');
      this.document.head.appendChild(link);
    }
    for (const [name, value] of Object.entries(attributes)) {
      link.setAttribute(name, value);
    }
  }
}

function deepestRoute(route: ActivatedRouteSnapshot): ActivatedRouteSnapshot {
  return route.firstChild ? deepestRoute(route.firstChild) : route;
}
