# Deployment

The app runs in the namespace `rent-vs-buy` of a shared k3s server. The server, its HTTPS entry point and the namespace come from [MartinSalm/portfolio-infra](https://github.com/MartinSalm/portfolio-infra); this folder holds only the app.

Every merge to `main` that passes CI is deployed automatically:

1. The `publish` job builds both images on a native ARM runner and pushes them to GHCR, tagged with the commit SHA and `latest`.
2. The `deploy` job opens an SSH tunnel to the server's Kubernetes API, which is closed to the internet, sets the image tag to the commit SHA, and runs `kubectl apply -k k8s`. It waits until the new pods are ready.
3. The job checks `https://<site address>/actuator/health`. If the site isn't healthy, the run goes red.

The Gateway sends `https://rent-or-buy.ch` to the frontend (nginx), which proxies `/api` to the backend. Plain HTTP and `www` are redirected there. cert-manager gets and renews the Let's Encrypt certificate. PostgreSQL can only be reached inside the namespace.

## What CI can do

- Its SSH key, for the user `tunnel`, can only open a tunnel to the Kubernetes API: no shell, no other port.
- Its Kubernetes account, `deployer`, can change config maps, services, deployments, stateful sets and routes in `rent-vs-buy` only. It can't read secrets, delete volumes, or touch other namespaces.

## One-time setup

In portfolio-infra, once the server exists:

```bash
kubectl --context portfolio apply -f cluster/sites/rent-vs-buy.yaml
ssh-keygen -t ed25519 -N "" -C "github-actions rent-vs-buy" -f ci-key
./scripts/setup-server.sh ci-key.pub
```

The database password, created by command and never written in a file:

```bash
kubectl --context portfolio -n rent-vs-buy create secret generic postgres --from-literal=password="$(openssl rand -base64 24)"
```

GitHub secrets, in the environment `production` (Settings → Environments → production), not at the repository level: only the deploy job can read them.

| Secret | Value |
|---|---|
| `DEPLOY_HOST` | The server's IP address |
| `DEPLOY_SSH_KEY` | The contents of `ci-key` (then delete the file) |
| `DEPLOY_KNOWN_HOSTS` | The server's line from `~/.ssh/known_hosts`: `ssh-keygen -F <ip>` |
| `KUBE_CA_CERT` | The cluster's certificate authority, from the kubeconfig: `certificate-authority-data`, base64-decoded |
| `KUBE_TOKEN` | `kubectl --context portfolio -n rent-vs-buy get secret deployer-token -o jsonpath='{.data.token}' \| base64 -d` |

The variable `SITE_ADDRESS` (environment `production`) is the domain, `rent-or-buy.ch`.

## Pitfalls

- **The tag in `kustomization.yaml` is not what runs.** CI replaces it with the commit SHA before applying. To deploy by hand, set the tag of the image you want first, or you roll back to an older version.
- **The database password can't be changed by changing the Secret alone.** PostgreSQL stores the password at its first start; change it in the database too.
- **Removing a manifest doesn't delete the object.** `kubectl apply` only creates and updates. Delete it by hand.
- **One backend replica.** The SNB import is scheduled inside the app; two copies would both import.
- **Environment secrets win over repository secrets with the same name.** The deploy job runs in the environment `production`: a stale secret there hides the one in the repository, and the job silently uses the old value.
