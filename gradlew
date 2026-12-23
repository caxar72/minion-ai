#!/bin/sh
# Lightweight Gradle bootstrap for Blox Arsenal.
# Downloads Gradle 8.14.3 on first run; no wrapper JAR is required.
set -eu
VERSION="8.14.3"
DIST_NAME="gradle-${VERSION}-bin"
BASE="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/blox-arsenal-${VERSION}"
GRADLE="$BASE/gradle-${VERSION}/bin/gradle"
if [ ! -x "$GRADLE" ]; then
  mkdir -p "$BASE"
  ZIP="$BASE/${DIST_NAME}.zip"
  URL="https://services.gradle.org/distributions/${DIST_NAME}.zip"
  echo "Downloading Gradle ${VERSION}..."
  if command -v curl >/dev/null 2>&1; then
    curl -fL "$URL" -o "$ZIP"
  elif command -v wget >/dev/null 2>&1; then
    wget -O "$ZIP" "$URL"
  else
    echo "Install curl or wget to download Gradle." >&2
    exit 1
  fi
  unzip -q -o "$ZIP" -d "$BASE"
  rm -f "$ZIP"
fi
exec "$GRADLE" "$@"
