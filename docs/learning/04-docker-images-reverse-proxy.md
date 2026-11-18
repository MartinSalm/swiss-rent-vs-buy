# 04 — Docker images and nginx reverse proxy

## What was done

1. `Dockerfile` (backend): multi-stage build, JDK to compile, JRE to run, non-root user, healthcheck.
2. `frontend/Dockerfile`: Node builds the Angular app, nginx serves the static files.
3. `frontend/nginx.conf`: nginx is the **reverse proxy**, the only entry point. It serves the UI and forwards `/api/*` and `/actuator/health` to the backend.
4. `compose.yaml`: `backend` and `frontend` services added under the `app` profile.

## Architecture

```
Browser ──► :8000  frontend container (nginx)
                    ├─ /                 → Angular static files (fallback to index.html)
                    ├─ /api/*            → backend:8080
                    └─ /actuator/health  → backend:8080
                                              │
                                    backend container (Spring Boot, not published on the host)
                                              │
                                    postgres container (:5432, volume postgres-data)
```

Inside Compose, containers reach each other **by service name** (`backend`, `postgres`) on a private network Compose creates. Only the ports listed under `ports:` are reachable from your machine.

## Key concepts

### Multi-stage builds
A `Dockerfile` can have several `FROM`. The first stage has the heavy build tools (JDK + Maven, or Node + npm); the last stage copies **only the result** (the jar, or the static files). Result: small images (backend ~340 MB with a JRE, frontend ~90 MB), and no compilers or source code in production, so a smaller attack surface.

### Layer caching
Each Dockerfile instruction is a cached layer. Dependencies are copied and downloaded **before** the source code:
```
COPY pom.xml ...           → RUN mvnw dependency:go-offline   (cached until pom.xml changes)
COPY src ...               → RUN mvnw package                  (rebuilt on every code change)
```
Changing a Java file doesn't re-download all dependencies. Same for `package.json` + `npm ci` in the frontend. Order your Dockerfile from "rarely changes" to "often changes".

### `.dockerignore`
Everything not ignored is sent to the Docker daemon as the *build context*. Ignoring `target/`, `node_modules/` and `.git/` makes builds faster and prevents local artifacts (or secrets) from leaking into images.

### Tests are skipped in the image build (`-DskipTests`)
Tests use Testcontainers, which needs Docker, and that isn't available inside a `docker build`. More importantly, **CI runs the tests before building the image**. The image build only packages already-tested code.

### Non-root container user
The backend runs as user `app`, not root. If the app is compromised, the attacker has fewer rights in the container. It's a common check in security scans.

### Healthchecks and `depends_on`
- Backend `HEALTHCHECK` calls `/actuator/health`.
- `depends_on: condition: service_healthy` → backend starts only when Postgres is ready; nginx starts only when the backend is healthy.
- `docker compose up --wait` blocks until everything is healthy, which is handy in scripts and CI.

### Reverse proxy
nginx is the single public entry point:
- **Same origin** for UI and API → no CORS (the same role the Angular dev proxy plays in development).
- **Controls what is exposed**: only `/actuator/health` is forwarded, other actuator endpoints (metrics, env...) stay private.
- Later: TLS (HTTPS), compression, caching and rate limiting are all configured here, not in the app.
- `try_files ... /index.html`: any unknown path returns the Angular app, so client-side routes work after a page refresh.

### Compose profiles
`backend` and `frontend` have `profiles: [app]`:
- `docker compose up -d` → only Postgres (daily development: you run the backend and `ng serve` yourself for fast reloads).
- `docker compose --profile app up -d --build` → the full stack in containers, the way it will run in production.

## Key commands

```bash
docker compose --profile app up -d --build --wait    # build images and run everything
open http://localhost:8000
docker compose --profile app logs -f backend         # follow backend logs
docker compose --profile app ps                      # status + health
docker compose --profile app down                    # stop everything

docker build -t rentvsbuy-backend .                  # build one image manually
docker images | grep swiss                           # image sizes
docker compose exec backend whoami                   # → app (non-root)
```

## Watch out for

- **Rebuild after code changes**: containers run the image, not your files. Use `--build`.
- **`localhost` inside a container is the container itself**, not your machine. Use the service name (`postgres`, `backend`).
- **Pin base image versions** (`eclipse-temurin:21-jre-alpine`, `nginx:1.30-alpine`, `node:26-alpine`), never `latest`, for reproducible builds.
- **Never put secrets in a Dockerfile** (`ENV PASSWORD=...`): they stay in the image layers forever. Pass them at runtime.
- **Disk usage grows** with every build: `docker system df`, and clean up with `docker image prune`.
