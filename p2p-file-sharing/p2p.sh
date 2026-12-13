#!/bin/sh
set -eu

PROJECT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)

if [ "$#" -eq 0 ]; then
    exec mvn -q -f "$PROJECT_DIR/pom.xml" exec:java
fi

exec mvn -q -f "$PROJECT_DIR/pom.xml" exec:java "-Dexec.args=$*"
