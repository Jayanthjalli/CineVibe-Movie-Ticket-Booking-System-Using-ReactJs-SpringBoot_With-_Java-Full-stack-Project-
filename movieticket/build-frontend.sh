#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")/frontend"
npm install
npm run build
mkdir -p ../src/main/resources/static
rm -rf ../src/main/resources/static/*
cp -R dist/. ../src/main/resources/static/
echo "React frontend copied into Spring Boot static resources."
