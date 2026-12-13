import { Injectable } from '@angular/core';
import {
  ActivatedRouteSnapshot,
  BaseRouteReuseStrategy,
  DetachedRouteHandle,
} from '@angular/router';

@Injectable()
export class KeepPagesAliveStrategy extends BaseRouteReuseStrategy {
  private readonly detachedPages = new Map<string, DetachedRouteHandle>();

  override shouldDetach(route: ActivatedRouteSnapshot): boolean {
    return route.routeConfig?.loadComponent !== undefined;
  }

  override store(route: ActivatedRouteSnapshot, handle: DetachedRouteHandle | null): void {
    const path = route.routeConfig?.path;
    if (path !== undefined && handle) {
      this.detachedPages.set(path, handle);
    }
  }

  override shouldAttach(route: ActivatedRouteSnapshot): boolean {
    const path = route.routeConfig?.path;
    return path !== undefined && this.detachedPages.has(path);
  }

  override retrieve(route: ActivatedRouteSnapshot): DetachedRouteHandle | null {
    const path = route.routeConfig?.path;
    return path === undefined ? null : (this.detachedPages.get(path) ?? null);
  }
}
