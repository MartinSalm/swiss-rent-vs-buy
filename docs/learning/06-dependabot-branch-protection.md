# 06 — Dependabot and branch protection

## What was done

`.github/dependabot.yml`: every week, Dependabot checks for new versions and opens pull requests for:
- Maven dependencies (`pom.xml`)
- npm dependencies (`frontend/package.json`), with Angular packages grouped together
- GitHub Actions versions (`ci.yml`)
- Base images in both `Dockerfile`s and in `compose.yaml`

Each Dependabot PR runs the CI, so you see immediately whether an update breaks something.

## Why it matters

- **Security**: most vulnerabilities in real projects come from outdated dependencies, not from your own code.
- **Small, frequent updates** are easy to review and to roll back. Updating two years of dependencies at once is a project of its own.
- **Grouping** (`groups:`) bundles related updates into one PR (e.g. all `@angular/*` packages must move together), so there's less noise.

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
