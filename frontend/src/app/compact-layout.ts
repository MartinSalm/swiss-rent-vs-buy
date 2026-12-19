import { isPlatformBrowser } from '@angular/common';
import { DestroyRef, inject, PLATFORM_ID, Signal, signal } from '@angular/core';

const COMPACT_LAYOUT_QUERY = '(max-width: 860px)';

export function compactLayoutSignal(): Signal<boolean> {
  if (!isPlatformBrowser(inject(PLATFORM_ID))) {
    return signal(false).asReadonly();
  }
  const mediaQuery = window.matchMedia(COMPACT_LAYOUT_QUERY);
  const isCompact = signal(mediaQuery.matches);
  const updateCompact = (event: MediaQueryListEvent) => isCompact.set(event.matches);
  mediaQuery.addEventListener('change', updateCompact);
  inject(DestroyRef).onDestroy(() => mediaQuery.removeEventListener('change', updateCompact));
  return isCompact.asReadonly();
}
