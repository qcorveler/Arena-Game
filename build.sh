#!/bin/bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
JAVA_HOME="${JAVA_HOME:-/opt/homebrew/opt/openjdk@17}"

if [[ ! -x "$JAVA_HOME/bin/javac" ]]; then
  echo "JDK 17 introuvable dans $JAVA_HOME" >&2
  echo "Installe-le avec: brew install openjdk@17" >&2
  exit 1
fi

export JAVA_HOME
export PATH="$JAVA_HOME/bin:$PATH"

if command -v python3 >/dev/null 2>&1; then
  PY=python3
elif command -v python >/dev/null 2>&1; then
  PY=python
else
  echo "Python est requis pour vérifier les ressources du JAR" >&2
  exit 1
fi

rm -rf "$ROOT/build" "$ROOT/dist"
mkdir -p "$ROOT/build/classes" "$ROOT/build/jar" "$ROOT/dist"

find "$ROOT/src" -name '*.java' > "$ROOT/build/sources.list"
javac --release 17 -encoding UTF-8 -d "$ROOT/build/classes" @"$ROOT/build/sources.list"

cp -R "$ROOT/src/images" "$ROOT/src/audio" "$ROOT/build/classes/"

cat > "$ROOT/build/MANIFEST.MF" << 'EOF'
Manifest-Version: 1.0
Main-Class: shootergame.jeu.Main

EOF

jar cfm "$ROOT/build/jar/ArenaGame.jar" "$ROOT/build/MANIFEST.MF" -C "$ROOT/build/classes" .
cp "$ROOT/build/jar/ArenaGame.jar" "$ROOT/dist/ArenaGame.jar"

"$PY" "$ROOT/tools/check_resources.py" "$ROOT" "$ROOT/build/jar/ArenaGame.jar"

jpackage \
  --type app-image \
  --name ArenaGame \
  --input "$ROOT/build/jar" \
  --main-jar ArenaGame.jar \
  --main-class shootergame.jeu.Main \
  --dest "$ROOT/dist" \
  --app-version 1.0 \
  --description "Shooter 2D Arena"

case "$(uname -s)" in
  Darwin)
    os=macos
    bundle="ArenaGame.app"
    ;;
  Linux)
    os=linux
    bundle="ArenaGame"
    ;;
  MINGW*|MSYS*|CYGWIN*)
    os=windows
    bundle="ArenaGame"
    ;;
  *)
    echo "Système non pris en charge pour l'archive: $(uname -s)" >&2
    exit 1
    ;;
esac

case "$(uname -m)" in
  arm64|aarch64) arch=aarch64 ;;
  x86_64|amd64) arch=x64 ;;
  *) arch="$(uname -m)" ;;
esac

archive="$ROOT/dist/ArenaGame-${os}-${arch}.zip"
rm -f "$archive"
if [[ "$os" == macos ]]; then
  ditto -c -k --keepParent "$ROOT/dist/$bundle" "$archive"
else
  (cd "$ROOT/dist" && zip -r "$archive" "$bundle")
fi

echo "JAR: $ROOT/dist/ArenaGame.jar"
echo "App: $ROOT/dist/$bundle"
echo "Archive: $archive"
