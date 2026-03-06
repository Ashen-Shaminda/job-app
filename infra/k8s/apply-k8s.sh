#!/usr/bin/env bash

set -euo pipefail

BASE_DIR="$(pwd)"

apply_dir() {
  local parent="$1"

  echo "Applying manifests in $parent"

  for dir in "$parent"/*; do
    if [[ -d "$dir" ]]; then
      echo "  -> $dir"
      kubectl apply -f "$dir"
    fi
  done
}

apply_dir "services"
sleep 5
apply_dir "bootstrap"

echo "All manifests applied successfully."
