# Swiss Rent vs Buy

A calculator that compares renting with buying a home in Switzerland. It covers Swiss affordability rules, cantonal costs, and the 2029 change to how homeownership is taxed.

## Why this project

- Almost everyone in Switzerland faces the rent-or-buy question, and the topic stays relevant and searchable.
- Generic calculators handle Swiss rules poorly.
- Timely hook: the reform ending taxation of the imputed rental value (Eigenmietwert) takes effect on 2029-01-01. Mortgage interest stops being deductible at the same time. So a buyer today faces two tax regimes, one before 2029 and one after.
- Portfolio goal (DevOps): testable pure logic, versioned data, CI/CD, and a public URL.

> **To verify against official sources before implementing:** the effective date of 2029-01-01 (Federal Council decision of 2026-04-01) and any transitional mortgage-interest relief for first-time buyers (reportedly up to 10 years on a declining scale).

## Swiss specifics to model

| Topic | Details |
|---|---|
| Affordability | Banks test affordability with a notional (imputed) interest rate rather than the actual one, plus maintenance costs and a maximum income ratio |
| Down payment | Minimum share of own funds; limits on using pillar 2 money |
| Transaction costs | Notary and land registry fees, which vary by canton |
| Resale | Property gains tax, which varies by canton and holding period |
| Amortization | Direct, or indirect through pillar 3a, which changes the tax impact |
| Invest the difference | ETF returns under Swiss tax treatment of private investors, plus the wealth tax effect |

Every rate, threshold, and percentage must come from a verified source and be stored as versioned data. None may be hard-coded.

## Scope

### MVP
1. **Calculation engine.** Inputs: price, down payment, rent, mortgage rate, expected ETF return, expected price growth, time horizon. Output: net worth over time for both scenarios.
2. **Sensitivity view.** A chart of when buying beats renting, based on returns and horizon. This is the core of the product.
3. **Cantonal parameters** for 1–2 cantons, stored as versioned data.

### Later
- Toggle between the tax regimes before and after 2029
- Saved scenarios with user accounts
- Shareable result link

## Data layer

A pure calculator is mostly stateless. The database must earn its place, not be added for show. There are three layers, with the first one at the center.

### 1. Historical data pipeline (core)
Backtest with real Swiss history instead of relying only on guessed returns. For example: "If you had bought in 2012 instead of renting and investing the difference in an ETF, where would you stand today?"

- Time series to ingest on a schedule: mortgage rates, reference rate, SARON, rent and house price indices, index returns (SMI, MSCI World in CHF)
- Scheduled jobs and idempotent imports
- Handling of data revisions and missing data
- A data freshness check in monitoring
- Candidate sources: SNB, Federal Statistical Office. **Check availability and licensing first.**

### 2. User accounts and saved scenarios
- Users, saved scenarios, shareable result links
- Versioned calculation results, so a past scenario can be recomputed with the rules of its year

### 3. Versioned reference data
- Cantonal tax parameters, fees and rules, each with an effective date
- The engine picks the rule set that applies to a given year (for example, before or after 2029)
- Managed through Flyway migrations

Together these give a real schema, migrations, background jobs, backups and a restore test.

**Open decision:** go with the backtesting angle, or switch to a project that is naturally data-heavy (for example, the AoE4 stats idea).

## Run locally

Requirements: Java 21, Node 26+, Docker.

```bash
# Database (PostgreSQL on :5432)
docker compose up -d --wait

# Backend (http://localhost:8080), applies Flyway migrations on startup
./mvnw spring-boot:run

# Frontend (http://localhost:4200), in a second terminal
cd frontend
npm install
npm start
```

The Angular dev server proxies `/api` and `/actuator` to the backend (see `frontend/proxy.conf.json`).

### Full stack in containers

```bash
docker compose --profile app up -d --build --wait   # http://localhost:8000
docker compose --profile app down
```

nginx serves the Angular build and reverse-proxies `/api` to the backend.

## Deployment

Every merge to `main` is deployed to a shared Kubernetes server (k3s on Hetzner Cloud, see [MartinSalm/portfolio-infra](https://github.com/MartinSalm/portfolio-infra)), with HTTPS. For the setup and how it works, see [k8s/README.md](k8s/README.md).

## Tech stack

- Spring Boot (calculation engine and API)
- PostgreSQL with Flyway migrations for tax, rate, and cantonal tables
- Spock data-driven tests for the engine's edge cases
- Docker Compose for local setup
- Scheduled jobs to import historical time series and refresh rates
- Backups and an automated restore test
- A CI pipeline that runs the full test matrix before each deploy

## Risks

- **Wrong numbers can drive a big decision.** Present results as estimates with explicit assumptions and a disclaimer, and publish the formulas.
- **Cantonal tax is complex.** Start with 1–2 cantons.
- **Competition.** Review existing Swiss rent-vs-buy calculators before building, and use what they miss as the angle.

## Monetization (if it gets traction)

- SEO traffic leading to ads
- Mortgage broker leads
- A paid tier with saved scenarios and detailed reports

Recommending financial products can raise regulatory questions in Switzerland. Handle that carefully.

## Next steps

- [ ] Decide between backtesting and a data-heavy project
- [ ] Research existing Swiss calculators
- [ ] Check historical data sources and their licensing (SNB, Federal Statistical Office)
- [x] Verify own funds, pillar 2 limit, notional rate and Vaud purchase fees (sources in `V3__seed_vaud_and_national_parameters.sql`)
- [x] Verify Genève purchase fees, Casatax and notary tariff (sources in `V14__seed_geneva_purchase_costs.sql`)
- [x] Verify Fribourg, Jura, Neuchâtel and Valais purchase fees and notary tariffs (sources in `V19__seed_fribourg_jura_neuchatel_valais_purchase_costs.sql`)
- [x] Verify Aargau, Basel-Landschaft, Basel-Stadt, Bern, Luzern, St. Gallen, Ticino and Zürich purchase fees and notary tariffs (sources in `V20__seed_eight_german_and_italian_speaking_cantons_purchase_costs.sql`)
- [x] Verify the purchase fees and notary tariffs of the last 12 cantons, with estimates for Uri, Zug and Schwyz where no official amount exists (sources in `V22__seed_last_twelve_cantons_purchase_costs.sql`)
- [ ] Verify the 2029 reform figures
- [ ] Define the calculation model (inputs, outputs, formulas)
- [ ] Set up the project skeleton (Spring Boot, Postgres, Docker Compose)
