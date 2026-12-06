#!/bin/bash
# Publishes MSG Mall to https://msg-mall.web.app (website + Android app download at /android)
# Run in Cloud Shell:  cd ~/msg-mall && git pull && bash deploy.sh
cd "$(dirname "$0")"
rm -f msg-mall.apk
mkdir -p download
echo "Getting the latest Android app..."
curl -sSL -o download/msg-mall-android.bin https://github.com/amahadyusuf-wq/msg-mall/releases/latest/download/msg-mall.apk
if npx -y firebase-tools@latest deploy --only hosting --project msg-mall --non-interactive; then
  echo ""; echo "DONE  Website: https://msg-mall.web.app   Android app: https://msg-mall.web.app/android"
else
  echo ""; echo "Retrying without the Android app file..."
  rm -rf download
  npx -y firebase-tools@latest deploy --only hosting --project msg-mall --non-interactive && echo "" && echo "DONE (website only)  https://msg-mall.web.app"
fi
