import { DestroyRef, inject, Signal, signal } from '@angular/core';

const COMPACT_LAYOUT_QUERY = '(max-width: 860px)';

export function compactLayoutSignal(): Signal<boolean> {
  const mediaQuery = window.matchMedia(COMPACT_LAYOUT_QUERY);
  const isCompact = signal(mediaQuery.matches);
  const updateCompact = (event: MediaQueryListEvent) => isCompact.set(event.matches);
  mediaQuery.addEventListener('change', updateCompact);
  inject(DestroyRef).onDestroy(() => mediaQuery.removeEventListener('change', updateCompact));
  return isCompact.asReadonly();
}
