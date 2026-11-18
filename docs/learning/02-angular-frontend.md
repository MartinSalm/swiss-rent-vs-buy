# 02 — Angular frontend

## What was done

1. Installed Node.js 26 LTS (official tarball, checksum verified) in `~/.local/node`, added to `PATH` in `~/.bashrc`.
2. Installed the Angular CLI globally (`npm install -g @angular/cli`).
3. Generated an Angular 22 app in `frontend/` (`ng new frontend --style=scss --ssr=false --skip-git`).
4. Built a landing page that shows whether the backend is up, using `/actuator/health`.
5. Configured a dev proxy so the frontend can call the backend.

## Architecture

```
Browser ──► :4200  Angular dev server (ng serve)
               │  /api/*, /actuator/*  (proxy.conf.json)
               ▼
            :8080  Spring Boot backend
```

Two separate apps in one repository (a *monorepo*): the backend at the root, the frontend in `frontend/`. Each has its own build tool (Maven / npm), its own tests, and later its own CI job and Docker image.

## Key concepts

### Node, npm and `package-lock.json`
- `package.json` lists dependencies with version ranges (`^22.2.0`).
- `package-lock.json` freezes the **exact** versions installed. Always commit it.
- `npm install` may update the lock file; **`npm ci`** installs exactly what the lock says and fails if it's inconsistent. Use `npm ci` in CI and Docker — same reproducibility idea as the Maven wrapper.
- `node_modules/` is never committed (rebuilt from the lock file).

### The dev proxy (`frontend/proxy.conf.json`)
The browser blocks calls from `localhost:4200` to `localhost:8080` (different origin → **CORS**). The Angular dev server forwards `/api` and `/actuator` to `:8080`, so the browser only ever talks to `:4200`. Same origin, no CORS config needed in Spring.

In production the same idea is handled by a reverse proxy (nginx, Traefik, a cloud load balancer) or by Spring Boot serving the built Angular files. We'll pick one when we do Docker.

### Dev server vs build
- `npm start` (`ng serve`): dev server with live reload, for coding only.
- `npm run build` (`ng build`): produces optimized static files in `frontend/dist/frontend/browser`. **That's what gets deployed**, not the dev server.

### Frontend tests
`npm test` runs Vitest. `app.spec.ts` mocks the HTTP call with `HttpTestingController`, so tests don't need a running backend. Rule: **unit tests must not depend on other running services** — otherwise CI becomes flaky.

## Key commands

```bash
source ~/.bashrc                 # once, if `node` is not found in an old terminal
cd frontend
npm install                      # local dev
npm ci                           # CI / Docker (exact lock file)
npm start                        # http://localhost:4200
npm test -- --watch=false        # run tests once (CI mode)
npm run build                    # production build → dist/
```

## Watch out for

- **Start the backend first**, otherwise the page shows "Backend: down" (expected, that's what the indicator is for).
- **Port already in use** (`EADDRINUSE` / `Port 8080 was already in use`): a previous run is still alive. Find it with `ss -ltnp | grep -E '4200|8080'` and stop it.
- **Node version**: Angular supports specific Node versions. CI and Docker must use the same major version as your machine (26). We'll pin it later (`.nvmrc` or `engines` in `package.json`).
- **Never commit `dist/`, `.angular/` or `node_modules/`** — they are in `frontend/.gitignore`.
