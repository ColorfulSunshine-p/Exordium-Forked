#!/usr/bin/env sh
# Builds Fabric 26.1/26.2/26.3 jars and collects them all in build/libs
# with URL-safe Modrinth-friendly filenames.
set -e
cd "$(dirname "$0")"
./gradlecw build -Pbuild.release=true --console=plain

out='build/libs'
mkdir -p "$out"
rm -f "$out"/*.jar

for v in 26.1-fabric 26.2-fabric 26.3-fabric; do
    src="versions/$v/build/libs"
    for jar in "$src"/*.jar; do
        [ -e "$jar" ] || continue
        cp -f "$jar" "$out/Exordium.Frorked+26.x-fabric-$v.jar"
        rm -f "$jar"
    done
done

echo
echo Jars collected in build/libs:
echo   Exordium.Frorked+26.x-fabric-26.1-fabric.jar
echo   Exordium.Frorked+26.x-fabric-26.2-fabric.jar
echo   Exordium.Frorked+26.x-fabric-26.3-fabric.jar
