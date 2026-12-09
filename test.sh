#!/bin/sh
# Spustenie automatizovanej testovacej sady BitLangTest (Linux / macOS)
set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
LIB="$SCRIPT_DIR/lib"

exec "$JAVA" -cp "$SCRIPT_DIR:$LIB/*" BitLangTest
