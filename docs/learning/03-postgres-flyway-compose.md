# 03 — PostgreSQL, Flyway and Docker Compose

## What was done

1. Installed Docker Engine in WSL (official apt repository, user added to the `docker` group).
2. `compose.yaml`: a PostgreSQL 18 container for local development.
3. Spring Boot connects to it through `spring.datasource.*` properties, overridable by environment variables.
4. Flyway runs SQL migrations from `src/main/resources/db/migration/` at startup. First migration: the `canton` table with the 26 Swiss cantons.
5. Tests start their own throwaway PostgreSQL with **Testcontainers**.

## How it fits together

```
Local dev                                   Tests (./mvnw test, CI)
─────────                                   ───────────────────────
docker compose up -d                        Testcontainers starts postgres:18-alpine
   └─ postgres:5432  (volume postgres-data)    on a random port, wires Spring to it,
./mvnw spring-boot:run                         destroys it after the tests
   └─ Flyway migrates, app on :8080
```

## Key concepts

### Docker Compose
`compose.yaml` describes services (containers), their config, ports and volumes. One command starts the whole environment the same way on every machine.
- **Image pinned to `postgres:18-alpine`**, never `latest`: `latest` changes under your feet, and a new Postgres major version cannot read old data files.
- **Named volume `postgres-data`**: data survives `docker compose down`. It's deleted only with `docker compose down -v`.
- **Healthcheck** (`pg_isready`): Docker knows when Postgres actually accepts connections, not just when the container started. `docker compose up -d --wait` waits for it.
- `${DB_PASSWORD:-rentvsbuy}`: value from the environment, with a default. `$$` escapes `$` so the variable is read inside the container.

### Configuration through environment variables
`application.properties` uses `${DB_URL:jdbc:postgresql://localhost:5432/rentvsbuy}`: the environment variable wins, otherwise the default applies. This is the **12-factor app** principle: same build artifact, different config per environment (dev, CI, prod). In production the values come from secrets, never from the repo.

### Flyway migrations
- Each schema change is a new file `V<n>__<description>.sql`, applied once, in order.
- Flyway records what it applied in the `flyway_schema_history` table, with a checksum.
- **Never modify a migration that has run anywhere** (checksum mismatch → the app refuses to start). Fix forward with a new `V2__...`.
- The schema is now versioned like code: reviewed in PRs, identical in every environment. This is how the README's "versioned reference data" will be stored.

### Testcontainers
`TestcontainersConfiguration` declares a `PostgreSQLContainer`; `@ServiceConnection` tells Spring Boot to use it as the datasource. Tests run against **the same database engine and version as production**, not an in-memory imitation (H2), and need nothing installed except Docker. CI runners on GitHub have Docker, so this works there too.

## Key commands

```bash
docker compose up -d --wait          # start Postgres, wait until healthy
docker compose ps                    # status
docker compose logs -f postgres      # logs
docker compose exec postgres psql -U rentvsbuy -d rentvsbuy   # SQL shell
docker compose down                  # stop (data kept)
docker compose down -v               # stop AND delete data (fresh DB)

./mvnw spring-boot:run               # app migrates the DB on startup
./mvnw test                          # tests use their own container
```

## Watch out for

- **Start Postgres before the app**, otherwise: `Connection to localhost:5432 refused`.
- **Port 5432 already used** (another local Postgres): change the left side of the mapping, e.g. `"5433:5432"`, and set `DB_URL`.
- **Postgres 18 images store data under `/var/lib/postgresql`** (older versions used `/var/lib/postgresql/data`). Mounting the old path is a classic upgrade pitfall.
- **The dev password is in the repo on purpose** (local only, port bound to your machine). Real environments must inject secrets via environment variables or a secret manager.
- **`docker` group = root-equivalent**: fine on your own machine, controlled carefully on servers.
- **First test run is slow** (image download). Later runs reuse the cached image.
