#!/bin/bash
# Publishes MSG Mall to https://msg-mall.web.app (website + Android app download at /android)
# Run in Cloud Shell:  cd ~/msg-mall && git pull && bash deploy.sh
cd "$(dirname "$0")"
FB="npx -y firebase-tools@latest"
if ! $FB projects:list --non-interactive >/dev/null 2>&1; then
  echo ""
  echo "=== One-time sign-in to Firebase ==="
  echo "Answer n to the first question, open the link it shows, sign in with your Google account,"
  echo "tap Allow, then copy the code and paste it back here."
  echo ""
  $FB login --no-localhost || { echo "Sign-in did not finish. Run the command again."; exit 1; }
fi
rm -f msg-mall.apk
mkdir -p download
echo "Getting the latest Android app..."
curl -sSL -o download/msg-mall-android.bin https://github.com/amahadyusuf-wq/msg-mall/releases/latest/download/msg-mall.apk
if $FB deploy --only hosting --project msg-mall --non-interactive; then
  echo ""; echo "DONE  Website: https://msg-mall.web.app   Android app: https://msg-mall.web.app/android"
else
  echo ""; echo "Retrying without the Android app file..."
  rm -rf download
  $FB deploy --only hosting --project msg-mall --non-interactive && echo "" && echo "DONE (website only)  https://msg-mall.web.app"
fi
