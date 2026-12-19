#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -ne 2 ]; then
  echo "Usage: $0 <image_tag> <site_address>" >&2
  exit 1
fi

image_tag="$1"
site_address="$2"

env_value() {
  grep -E "^$1=" .env 2>/dev/null | tail -n 1 | cut -d '=' -f 2-
}

for required_key in DB_NAME DB_USERNAME DB_PASSWORD; do
  if [ -z "$(env_value "$required_key")" ]; then
    echo ".env must define DB_NAME, DB_USERNAME and DB_PASSWORD" >&2
    exit 1
  fi
done

set_env_value() {
  sed -i "/^$1=/d" .env
  if [ -n "$(tail -c 1 .env)" ]; then
    echo >> .env
  fi
  echo "$1=$2" >> .env
}

set_env_value IMAGE_TAG "$image_tag"
set_env_value SITE_ADDRESS "$site_address"

docker compose pull
docker compose up -d --wait --remove-orphans
docker image prune --all --force
# Compose does not restart Caddy when only the mounted Caddyfile changes.
docker compose exec -T caddy caddy reload --config /etc/caddy/Caddyfile
