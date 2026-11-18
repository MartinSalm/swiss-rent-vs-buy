# 06 — Dependabot and branch protection

## What was done

`.github/dependabot.yml`: **once a month**, Dependabot checks for new versions and opens **one grouped pull request per area**:
- Maven dependencies (`pom.xml`)
- npm dependencies (`frontend/package.json`)
- GitHub Actions versions (`ci.yml`)
- Base images in both `Dockerfile`s
- Images in `compose.yaml`

So at most 5 PRs a month, each reviewable in a few minutes. Each Dependabot PR runs the CI, so you see immediately whether an update breaks something.

### Why monthly and grouped, not "check everything every 6 months"
Updating rarely feels like less work, but it piles up: after 6 months you get dozens of updates at once, several major versions, breaking changes mixed together, and no way to tell which one broke the build. Security fixes also wait 6 months. A monthly, grouped rhythm keeps the effort small and regular, which is what large teams do.

## Why it matters

- **Security**: most vulnerabilities in real projects come from outdated dependencies, not from your own code.
- **Small, frequent updates** are easy to review and to roll back. Updating two years of dependencies at once is a project of its own.
- **Grouping** (`groups:`) bundles all updates of an area into one PR (e.g. all `@angular/*` packages must move together anyway), so there's less noise.

## What is ignored, and why

The first Dependabot run opened two PRs that had to be refused:
- **TypeScript 6 → 7**: CI failed at `npm ci` with `ERESOLVE`, because `@angular/build` 22 requires `typescript >=6.0 <6.1`. Angular decides which TypeScript it supports, and `ng update` moves both together. → TypeScript minor and major updates are ignored.
- **`eclipse-temurin` 21 → 25 (runtime image)**: the build stage still compiles with JDK 21. Changing the Java version is a project decision (pom, CI, both Dockerfiles at once). → Major Docker image updates are ignored.

The same rule protects `postgres:18`: a new Postgres major version **cannot read the data files of the previous one**, so it needs a planned migration (dump/restore or `pg_upgrade`), never a blind bump.

**Rule: automate patch and minor updates; plan major upgrades.**

## Reviewing a Dependabot PR

1. Check that CI is green.
2. Read the PR description: version jump (patch / minor / **major**) and changelog link.
3. Patch and minor with green CI: merge. Major: read the migration notes first.
4. To ignore an update: comment `@dependabot ignore this major version` on the PR.

## Branch protection (to enable when the repo is public)

Not available for **private** repos on the free GitHub plan (needs Pro, or a public repo). Once public:

```bash
gh api -X PUT repos/MartinSalm/swiss-rent-vs-buy/branches/main/protection \
  --input - <<'EOF'
{
  "required_status_checks": { "strict": true, "contexts": ["Backend tests", "Frontend tests and build", "Docker images"] },
  "enforce_admins": false,
  "required_pull_request_reviews": null,
  "restrictions": null,
  "allow_force_pushes": false,
  "allow_deletions": false
}
EOF
```

Or GitHub → Settings → Branches (or Rules → Rulesets) → protect `main`: require status checks to pass, block force pushes.

Effect: nobody (not even you, if admins are enforced) can push broken code to `main`. Every change goes through a branch, a PR and a green CI. This is the standard workflow in teams and the main thing reviewers look for in a DevOps portfolio.

## Watch out for

- **Don't auto-merge everything blindly.** Green CI only proves what the tests cover.
- **Major Angular / Spring Boot upgrades** often need code changes. Use their official upgrade guides (`ng update`, Spring Boot migration notes).
- **Status check names** in branch protection must match the job `name:` values in `ci.yml` exactly. Renaming a job silently blocks merges.
