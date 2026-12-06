#!/bin/bash
# Publishes MSG Mall to https://msg-mall.web.app (website + Android app download)
# Run in Cloud Shell:  cd ~/msg-mall && git pull && bash deploy.sh
set -e
cd "$(dirname "$0")"
echo "Getting the latest Android app..."
curl -sSL -o msg-mall.apk https://github.com/amahadyusuf-wq/msg-mall/releases/latest/download/msg-mall.apk
npx -y firebase-tools@latest deploy --only hosting --project msg-mall --non-interactive
echo ""
echo "DONE  Website: https://msg-mall.web.app   Android app: https://msg-mall.web.app/msg-mall.apk"
