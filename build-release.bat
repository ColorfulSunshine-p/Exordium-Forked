@echo off
rem Builds Fabric 26.1/26.2/26.3 jars and collects them all in build\libS
rem with URL-safe Modrinth-friendly filenames.
call "%~dp0gradlecw.bat" build -Pbuild.release=true --console=plain
if errorlevel 1 exit /b 1

set "OUT=%~dp0build\libs"
if not exist "%OUT%" mkdir "%OUT%"
for %%F in ("%OUT%\*.jar") do del /Q "%%F"

for %%V in (26.1-fabric 26.2-fabric 26.3-fabric) do call :collect "%%V"
echo.
echo Jars collected in build\libs:
echo   Exordium.Frorked+26.x-fabric-26.1-fabric.jar
echo   Exordium.Frorked+26.x-fabric-26.2-fabric.jar
echo   Exordium.Frorked+26.x-fabric-26.3-fabric.jar
exit /b 0

:collect
setlocal
set "SRC=%~dp0versions\%~1\build\libs"
set "DST=%~dp0build\libs\Exordium.Frorked+26.x-fabric-%~1.jar"
for %%F in ("%SRC%\*.jar") do (
    copy /Y "%%F" "%DST%" >nul
    del /Q "%%F"
)
endlocal
exit /b 0
