# 01 — Project setup and GitHub

## What was done

1. Generated a Spring Boot 4.1 / Java 21 / Maven project with [Spring Initializr](https://start.spring.io).
2. Initialized a git repository on branch `main`.
3. Installed the GitHub CLI (`gh`), authenticated, configured the git identity.
4. Created a private GitHub repo and pushed the first commit.

## Project layout

```
pom.xml                   Maven build: dependencies, plugins, Java version
mvnw, mvnw.cmd, .mvn/     Maven wrapper (see below)
src/main/java/...         Application code
src/main/resources/       Configuration (application.properties)
src/test/java/...         Tests
frontend/                 Angular app (step 02)
docs/learning/            This log
```

## Key concepts

### Maven wrapper (`./mvnw`)
A script committed in the repo that downloads the exact Maven version defined in `.mvn/wrapper/maven-wrapper.properties`.

**Why it matters for DevOps:** every machine (your laptop, a colleague's, the CI server) builds with the same Maven version, without installing anything. This is *reproducible builds*, a core DevOps principle. Always use `./mvnw`, never a globally installed `mvn`.

### Spring Boot starters
`pom.xml` declares "starters" — bundles of dependencies:
- `spring-boot-starter-web`: HTTP server (Tomcat embedded) and REST.
- `spring-boot-starter-validation`: input validation (`@NotNull`, `@Positive`...).
- `spring-boot-starter-actuator`: operational endpoints, notably `/actuator/health`.

**Actuator is a DevOps tool.** `/actuator/health` returns `{"status":"UP"}` when the app is healthy. Load balancers, Docker healthchecks and Kubernetes probes call it to decide whether to send traffic to the app or restart it. You'll use it again for Docker Compose and monitoring.

### The default test
`SwissRentVsBuyApplicationTests.contextLoads()` starts the whole Spring context. It fails if the configuration is broken (missing bean, bad property). Cheap and valuable as a first CI check.

### `.gitignore` and `.gitattributes`
- `.gitignore` keeps build outputs (`target/`, `node_modules/`, `dist/`) and local files out of git. Rule: **commit sources, never build artifacts** — artifacts are rebuilt by CI.
- `.gitattributes` fixes line endings (`mvnw` must keep LF or it breaks on Linux; `mvnw.cmd` uses CRLF for Windows). The warning `LF will be replaced by CRLF` on `mvnw.cmd` is expected.

### GitHub authentication
`gh auth login` stores an OAuth token in `~/.config/gh/hosts.yml`, and `gh auth setup-git` tells git to use it for HTTPS pushes. No password in the repo, no token in the remote URL.

## Key commands

```bash
./mvnw test                      # compile + run tests
./mvnw spring-boot:run           # start the app on :8080
curl localhost:8080/actuator/health

git status / git add / git commit / git push
gh repo view --web               # open the repo in the browser
gh auth status                   # check who you're logged in as
```

## Watch out for

- **Never commit secrets** (tokens, passwords, `.env`, `.claude/settings.local.json`). Once pushed, assume a secret is leaked: rotate it, don't just delete the commit.
- **Git identity**: your commits use `user.email` from `git config`. To get them counted on your GitHub profile, that email must be listed in GitHub → Settings → Emails.
- **Repo visibility**: the repo is private. Make it public when you want it in your portfolio (`gh repo edit --visibility public --accept-visibility-change-consequences`).
- **Honest history**: small, real commits with clear messages are the best portfolio signal.
