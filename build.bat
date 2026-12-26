@echo off
setlocal
rem === ???????????? ???????????? GateTest APK ?????? Gradle ===
rem javac -> d8 -> aapt2 link -> zipalign -> apksigner

set SDK=C:\BAT\android\SDK
set JDKBIN=C:\Program Files\Java\jdk-24\bin
set BT=%SDK%\build-tools\36.1.0
set PLATFORM=%SDK%\platforms\android-28\android.jar
set SRC=src
set OUT=build
set CLASSES=%OUT%\classes
set DEX=%OUT%\dex

if not exist "%PLATFORM%" (
    echo ????????????: ???? ???????????? %PLATFORM%
    exit /b 1
)

if exist "%OUT%" rmdir /s /q "%OUT%"
mkdir "%CLASSES%" 2>nul
mkdir "%DEX%" 2>nul
mkdir "%OUT%\apk" 2>nul

echo == [1/6] javac ==
dir /s /b "%SRC%\*.java" > "%OUT%\sources.txt"
javac -encoding UTF-8 --release 8 -classpath "%PLATFORM%" -d "%CLASSES%" @%OUT%\sources.txt
if errorlevel 1 goto :err

echo == [2/6] jar classes ==
"%JDKBIN%\jar.exe" --create --file "%OUT%\classes.jar" -C "%CLASSES%" .
if errorlevel 1 goto :err

echo == [3/6] d8 (dex) ==
call "%BT%\d8.bat" --min-api 28 --lib "%PLATFORM%" --output "%DEX%" "%OUT%\classes.jar"
if errorlevel 1 goto :err

echo == [4/6] aapt2 link ==
call "%BT%\aapt2.exe" link -o "%OUT%\base.apk" --manifest AndroidManifest.xml -I "%PLATFORM%" --min-sdk-version 28 --target-sdk-version 28
if errorlevel 1 goto :err

echo == [5/6] add dex + zipalign ==
"%JDKBIN%\jar.exe" --update --file "%OUT%\base.apk" -C "%DEX%" classes.dex
if errorlevel 1 goto :err
"%BT%\zipalign.exe" -f 4 "%OUT%\base.apk" "%OUT%\aligned.apk"
if errorlevel 1 goto :err

echo == [6/6] apksigner ==
if not exist gate.keystore (
    "%JDKBIN%\keytool.exe" -genkeypair -keystore gate.keystore -alias gate -storepass android -keypass android -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=VhalRead, OU=Test, O=Test, L=City, C=RU"
)
call "%BT%\apksigner.bat" sign --ks gate.keystore --ks-pass pass:android --key-pass pass:android --out VhalRead.apk "%OUT%\aligned.apk"
if errorlevel 1 goto :err

call "%BT%\apksigner.bat" verify VhalRead.apk
echo.
echo ============================================================
echo  ??????????: VhalRead.apk ?????????? (%OUT%\..\VhalRead.apk)
echo  ??????????????????: adb install -r VhalRead.apk
echo ============================================================
exit /b 0

:err
echo.
echo ============================================================
echo  ???????????? ???????????? (????. ?????????? ????????)
echo ============================================================
exit /b 1