@echo off
setlocal

REM Uso:
REM   configurar-android-sdk.bat
REM   configurar-android-sdk.bat "C:\caminho\do\Android\Sdk"

set "PROJECT_DIR=%~dp0"
set "SDK_DIR=%~1"
if "%SDK_DIR%"=="" set "SDK_DIR=%LOCALAPPDATA%\Android\Sdk"

if not exist "%SDK_DIR%" (
  echo [ERRO] SDK nao encontrado em: "%SDK_DIR%"
  exit /b 1
)

REM Atualiza local.properties do projeto
set "SDK_PROP=%SDK_DIR:\=/%"
> "%PROJECT_DIR%local.properties" echo sdk.dir=%SDK_PROP%

REM Variaveis de ambiente (usuario)
setx ANDROID_HOME "%SDK_DIR%" >nul
setx ANDROID_SDK_ROOT "%SDK_DIR%" >nul

REM Adiciona tools no PATH do usuario sem duplicar
powershell -NoProfile -ExecutionPolicy Bypass -Command ^
  "$sdk=$env:SDK_DIR; $userPath=[Environment]::GetEnvironmentVariable('Path','User');" ^
  "$parts=@(); if($userPath){$parts=$userPath -split ';' | Where-Object {$_};}" ^
  "$add=@($sdk+'\platform-tools',$sdk+'\emulator',$sdk+'\cmdline-tools\latest\bin');" ^
  "foreach($a in $add){ if((Test-Path $a) -and -not ($parts -contains $a)){ $parts += $a } }" ^
  "[Environment]::SetEnvironmentVariable('Path', ($parts -join ';'), 'User')"

echo.
echo OK: local.properties atualizado.
echo OK: ANDROID_HOME e ANDROID_SDK_ROOT configurados.
echo Feche e abra o terminal/Android Studio.
echo Rode: gradlew.bat clean assembleDebug

