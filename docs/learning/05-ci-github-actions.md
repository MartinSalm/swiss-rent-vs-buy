# 05 — Continuous Integration with GitHub Actions

## What was done

`.github/workflows/ci.yml` runs on every push to `main` and on every pull request:

```
backend  (./mvnw verify, Testcontainers PostgreSQL) ─┐
                                                     ├─► docker (build both images)
frontend (npm ci → test → build)  ───────────────────┘
```

`frontend/.nvmrc` pins the Node major version (26), read by CI and by version managers like `nvm`.

## Key concepts

### Workflow, jobs, steps
- A **workflow** is a YAML file in `.github/workflows/`, triggered by events (`on:`).
- **Jobs** run in parallel on fresh virtual machines (`runs-on: ubuntu-latest`), unless linked with `needs:`.
- **Steps** run in order inside a job: either a shell command (`run:`) or a reusable action (`uses:`).

### Why this shape
- `backend` and `frontend` are independent, so they **run in parallel**: faster feedback.
- `docker` has `needs: [backend, frontend]`: images are built only from **tested** code. That's the quality gate.
- Building the images in CI catches a broken `Dockerfile` before anyone tries to deploy.

### Reproducibility in CI
- `./mvnw` → same Maven version as locally.
- `npm ci` → exact versions from `package-lock.json`.
- `.nvmrc` and `java-version: 21` → same runtimes as locally.
- If it passes locally but fails in CI (or the reverse), one of these is usually not pinned.

### Caching
`cache: maven` / `cache: npm` save the downloaded dependencies between runs, keyed on `pom.xml` / `package-lock.json`. A change to those files invalidates the cache. Typical gain: minutes per run.

### Small security habits
- `permissions: contents: read`: the workflow's token can only read the repo. Give the minimum, add rights per job when needed (e.g. pushing images).
- Actions pinned to a major version (`@v7`). Stricter teams pin to a full commit SHA, since a tag can be moved.
- `concurrency` + `cancel-in-progress`: a new push cancels the outdated run on the same branch, so no wasted minutes.

### `-B` (batch mode)
Maven's non-interactive mode: no progress bars or colors, cleaner logs in CI.

## Key commands

```bash
gh run list                   # recent runs
gh run watch                  # follow the current run live
gh run view --log-failed      # logs of the failed steps only
gh run rerun <id> --failed    # rerun failed jobs
gh workflow view CI --web     # open in the browser
```

Or on GitHub: **Actions** tab, or the ✓/✗ icon next to a commit.

## Watch out for

- **CI red = stop.** Fix it before pushing anything else. A CI that's often red gets ignored, and then it's useless.
- **Workflow YAML is indentation-sensitive.** A mistake shows as "Invalid workflow file" in the Actions tab.
- **`ubuntu-latest` moves** to new Ubuntu versions over time. Pin `ubuntu-24.04` (or newer) if a build depends on the OS.
- **Free minutes are limited for private repos** (public repos are free). The concurrency setting and caching help.
- **Next step: protect `main`** so a PR can only be merged when CI is green.
