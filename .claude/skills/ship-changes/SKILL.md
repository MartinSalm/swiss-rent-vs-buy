---
name: ship-changes
description: Use when committing, pushing or opening a pull request in this repo - branch, commit and PR workflow
---

# Ship changes

1. **Branch.** Every new series of changes gets a dedicated branch from an up-to-date `main` (`feat/...`, `fix/...`, `docs/...`, `chore/...`), unless already on a branch the user created.
2. **Verify before committing.** Commit only at the end of a finished, verified step:
   - backend: `./mvnw -B verify`
   - frontend: `cd frontend && npm test -- --watch=false && npm run build`
3. **Commit.** Few commits per PR (typically one per deliverable: backend, frontend, docs), not one per TDD step or fix. One subject per commit, Conventional Commits (`feat:`, `fix:`, `docs:`, `chore:`, `test:`, `ci:`, `refactor:`). Commit and push are allowed without asking.
4. **Never stage** files the user changed outside the task, nor local-only folders (`docs/learning/`, `docs/superpowers/`).
5. **Push and open the PR** with `gh pr create --base main`. Description: short "what" and "why".
6. **Stop.** Never merge the PR; the user reviews and merges it on GitHub.

No Claude attribution anywhere (commits, PR title or body).
