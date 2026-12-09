#!/bin/sh
# Kompilacny skript pre BitLang (Linux / macOS)
# Vyzaduje JDK 21 alebo novsi
set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
JAVAC="${JAVA_HOME:+$JAVA_HOME/bin/}javac"
LIB="$SCRIPT_DIR/lib"
OUT="$SCRIPT_DIR/lang/bitlang"

mkdir -p "$OUT"

echo "[1/3] Generovanie Java a ANTLR4 suborov pomocou SLANG..."
"$JAVA" -cp "$LIB/*" slang.Main -d "$OUT" "$SCRIPT_DIR/BitLang.txt"

echo "[2/3] Generovanie lexera a parsera pomocou ANTLR4..."
"$JAVA" -cp "$LIB/antlr4.jar" org.antlr.v4.Tool "$OUT/BitLang.g4"

echo "[3/3] Kompilacia Java suborov (JDK 21+)..."
"$JAVAC" -cp "$LIB/antlr4.jar:$SCRIPT_DIR" "$SCRIPT_DIR/Main.java" "$SCRIPT_DIR/BitLangTest.java"

echo "Kompilacia prebehla uspesne."
