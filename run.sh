#!/bin/sh
# Spustenie interpretera BitLang (Linux / macOS)
# Pouzitie:
#   ./run.sh tests/01_spec_example.bl
#   echo "load 13; shl 2; xor 7; not" | ./run.sh
set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
LIB="$SCRIPT_DIR/lib"

exec "$JAVA" -cp "$SCRIPT_DIR:$LIB/*" Main "$@"
