# Deployment

Every merge to `main` that passes CI is deployed automatically:

1. The `publish` job builds both images on a native ARM runner and pushes them to GHCR, tagged with the commit SHA and `latest`.
2. The `deploy` job copies `compose.prod.yaml`, `Caddyfile` and `remote-deploy.sh` to the server over SSH, then runs `remote-deploy.sh <sha> <site address>`. The script pulls the images and restarts the stack.
3. The job checks `https://<site address>/actuator/health`. If the site isn't healthy, the run goes red.

On the server, Caddy is the only container that publishes ports (80 and 443). It obtains and renews the Let's Encrypt certificate and forwards traffic to the frontend (nginx), which proxies `/api` to the backend. Postgres can only be reached on the internal Docker network.

## One-time setup

### 1. Hetzner Cloud account

Create an account at [console.hetzner.cloud](https://console.hetzner.cloud). Hetzner verifies new customers: it may ask for a payment method, an ID document or a PayPal account. Then create a project, for example `swiss-rent-vs-buy`.

### 2. Deploy key

GitHub Actions uses a dedicated key pair to log in as the `deploy` user, separate from your personal key.

```bash
ssh-keygen -t ed25519 -f deploy_key -C deploy -N ""
```

Copy `cloud-init.yaml`, and in the copy replace `<DEPLOY_PUBLIC_KEY>` with the contents of `deploy_key.pub`. Never commit `deploy_key`.

### 3. Firewall

In the project: Firewalls → Create firewall, with inbound rules for TCP 22, TCP 80, TCP 443 and ICMP from any IPv4/IPv6. The firewall is free, and Hetzner filters at the network level before traffic reaches the server, so Docker can't bypass it (see Pitfalls).

### 4. Create the server

Servers → Add server:

- Location: Falkenstein, Nuremberg or Helsinki (where ARM servers are offered)
- Image: Ubuntu, latest LTS
- Type: Shared vCPU → **Arm64 (Ampere)** → `CAX11` (2 vCPU, 4 GB)
- Networking: keep **public IPv4** on. It costs a little extra, but GitHub's runners have no IPv6, so the deploy job needs IPv4.
- SSH keys: add your personal public key (`~/.ssh/id_ed25519.pub`). Hetzner installs it for `root`, and the server gets no root password.
- Firewalls: select the firewall from step 3
- Cloud config: paste your edited copy of `cloud-init.yaml`

When the server first boots, cloud-init installs Docker and creates the `deploy` user. Check that it finished:

```bash
ssh root@<ip> cloud-init status --wait
```

### 5. Database secrets on the server

```bash
ssh root@<ip>
sudo -u deploy bash -c 'cd ~/app && umask 077 && cat > .env <<EOF
DB_NAME=rentvsbuy
DB_USERNAME=rentvsbuy
DB_PASSWORD=$(openssl rand -hex 32)
EOF'
```

`.env` exists only on the server. The deploy job adds `IMAGE_TAG` and `SITE_ADDRESS` to it, so manual `docker compose` commands in `~/app` always target the deployed version.

### 6. GitHub Environment

Repository → Settings → Environments → New environment `production`:

- Deployment branches: only `main`
- Secrets:
  - `DEPLOY_HOST`: the server's public IPv4
  - `DEPLOY_SSH_KEY`: the contents of `deploy_key` (the private key)
  - `DEPLOY_KNOWN_HOSTS`: the output of `ssh-keyscan -t ed25519 <ip>`
- Variable `SITE_ADDRESS`: the IP with dashes plus `.sslip.io`, for example `91-99-1-2.sslip.io`

`DEPLOY_KNOWN_HOSTS` pins the server's identity: the job refuses to connect if the host key changes. Never replace it with `StrictHostKeyChecking=no`.

### 7. First deploy

Merge a PR into `main` (or re-run the latest `main` workflow). The server pulls the images without credentials, so they must be public. If GHCR created the packages as private, this first `deploy` fails at `docker compose pull`: that's expected. Open both packages (your GitHub profile → Packages → Package settings → Change visibility → Public), then re-run the failed `deploy` job.

## Switching to a domain

1. At your registrar, create an `A` record pointing the domain to the server's IPv4.
2. Set the `SITE_ADDRESS` variable to the domain.
3. Re-run the latest deploy. Caddy gets a certificate for the new name.

Also create an `A` record for `www`: Caddy redirects `www.<domain>` to the domain. The public address is also written in `frontend/src/app/page-metadata.strategy.ts`, `frontend/src/index.html`, `frontend/public/robots.txt` and `frontend/public/sitemap.xml`, because search engines need absolute URLs.

## Imported data

The backend imports the SNB average rate for new 10-year fixed mortgages (cube `zikrepro`) into the `parameter` table. It checks the SNB every day at 06:00 (Europe/Zurich) and once at startup, and downloads only when the SNB has published a new edition. Every run is logged in the `import_run` table. The import is enabled with `SNB_IMPORT_ENABLED=true` (set in `compose.prod.yaml`).

`GET /api/data-freshness` returns 200 when the newest month is recent enough and 503 when it is stale (threshold `snb.import.max-age`, 75 days by default). It is separate from `/actuator/health`, so a late SNB publication never fails a deploy.

The `Data freshness` workflow calls that endpoint every day. When the data is stale the run fails and GitHub emails you. GitHub disables scheduled workflows after 60 days without repository activity: re-enable it in the Actions tab if that happens.

## Rollback

- Preferred: in GitHub Actions, open the run of an earlier working commit and re-run its `deploy` job. That redeploys that commit's image tag.
- From the server: set `IMAGE_TAG=<sha>` in `~/app/.env`, then run `docker compose up -d` in `~/app`.
- Flyway migrations only run forward. Rolling back to a version older than an applied migration is not supported.

## Pitfalls

- **Docker bypasses ufw.** Published container ports are opened by Docker's own iptables rules, before ufw sees the traffic. That's why only Caddy publishes ports, Postgres has no `ports:` entry, and filtering is done by the Hetzner firewall outside the server.
- **The `docker` group is root-equivalent.** Whoever holds the deploy key controls the server. It only exists in the `production` environment.
- **Let's Encrypt rate limits.** The `caddy-data` volume keeps certificates across restarts. Don't delete it with `docker compose down -v`.
