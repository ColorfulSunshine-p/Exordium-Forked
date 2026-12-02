#!/usr/bin/env sh
# Builds the three Fabric 26.x jars with the exact mod version string, then
# leaves exactly one jar per version folder, all with the same shared filename.
set -e
cd "$(dirname "$0")"
./gradlecw build -Pbuild.release=true --console=plain

name='Exordium Frorked+26.x-fabric.jar'
for v in 26.1-fabric 26.2-fabric 26.3-fabric; do
    dir="versions/$v/build/libs"
    rm -f "$dir/$name"
    for jar in "$dir"/*.jar; do
        [ -e "$jar" ] || continue
        cp -f "$jar" "$dir/$name"
    done
    for jar in "$dir"/*.jar; do
        [ "$(basename "$jar")" = "$name" ] || rm -f "$jar"
    done
done

echo
echo Done. Jars:
echo   versions/26.1-fabric/build/libs/Exordium Frorked+26.x-fabric.jar
echo   versions/26.2-fabric/build/libs/Exordium Frorked+26.x-fabric.jar
echo   versions/26.3-fabric/build/libs/Exordium Frorked+26.x-fabric.jar
