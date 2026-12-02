@echo off
rem Builds the three Fabric 26.x jars with the exact mod version string, then
rem leaves exactly one jar per version folder, all with the same shared filename.
call "%~dp0gradlecw.bat" build -Pbuild.release=true --console=plain
if errorlevel 1 exit /b 1

for %%V in (26.1-fabric 26.2-fabric 26.3-fabric) do (
    set "J=%~dp0versions\%%V\build\libs\Exordium Frorked+26.x-fabric.jar"
    call :clean "%%V"
)
echo.
echo Done. Jars:
echo   versions\26.1-fabric\build\libs\Exordium Frorked+26.x-fabric.jar
echo   versions\26.2-fabric\build\libs\Exordium Frorked+26.x-fabric.jar
echo   versions\26.3-fabric\build\libs\Exordium Frorked+26.x-fabric.jar
exit /b 0

:clean
setlocal
set "D=%~dp0versions\%~1\build\libs"
set "N=Exordium Frorked+26.x-fabric.jar"
if exist "%D%\%N%" del /Q "%D%\%N%"
for %%F in ("%D%\*.jar") do copy /Y "%%F" "%D%\%N%" >nul
for %%F in ("%D%\*.jar") do if /I not "%%~nxF"=="%N%" del /Q "%%F"
endlocal
exit /b 0
