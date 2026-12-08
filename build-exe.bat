@echo off
setlocal

set "ROOT=%~dp0"
set "FXDIR=%USERPROFILE%\.m2\repository\org\openjfx"
set "FXVER=25.0.5"
set "MAVEN_OPTS=--enable-native-access=ALL-UNNAMED"

where mvn >nul 2>&1
if errorlevel 1 (
    echo Maven tidak ditemukan di PATH.
    echo Install Maven 3.9+ terlebih dahulu, lalu jalankan ulang script ini.
    pause
    exit /b 1
)

echo [1/5] Tutup instance ElysiumRPG lama (jika ada)...
taskkill /F /IM ElysiumRPG.exe >nul 2>&1

echo [2/5] Compile project...
call mvn -q clean compile
if errorlevel 1 goto :fail

echo [3/5] Bersihkan output lama...
if exist "%ROOT%dist\ElysiumRPG" rmdir /s /q "%ROOT%dist\ElysiumRPG"
if exist "%ROOT%dist\ElysiumRPG.zip" del /q "%ROOT%dist\ElysiumRPG.zip"
if not exist "%ROOT%dist" mkdir "%ROOT%dist"

echo [4/5] Buat EXE app-image...
set "MP=%ROOT%target\classes;%FXDIR%\javafx-base\%FXVER%\javafx-base-%FXVER%-win.jar;%FXDIR%\javafx-graphics\%FXVER%\javafx-graphics-%FXVER%-win.jar;%FXDIR%\javafx-controls\%FXVER%\javafx-controls-%FXVER%-win.jar;%FXDIR%\javafx-fxml\%FXVER%\javafx-fxml-%FXVER%-win.jar"

jpackage --type app-image --name ElysiumRPG --app-version 1.0.0 --dest "%ROOT%dist" --module-path "%MP%" --module com.elysium.rpg/com.elysium.rpg.RpgApplication --java-options "--enable-native-access=javafx.graphics"
if errorlevel 1 goto :fail

echo [5/5] Buat ZIP portable...
pushd "%ROOT%dist"
tar -a -cf ElysiumRPG.zip ElysiumRPG
set "TAR_CODE=%ERRORLEVEL%"
popd
if not "%TAR_CODE%"=="0" goto :fail

echo.
echo SELESAI.
echo EXE : %ROOT%dist\ElysiumRPG\ElysiumRPG.exe
echo ZIP : %ROOT%dist\ElysiumRPG.zip
echo.
pause
exit /b 0

:fail
echo.
echo GAGAL membuat EXE.
pause
exit /b 1
