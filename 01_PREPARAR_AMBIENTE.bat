@echo off
chcp 65001 >nul
title B1GZERAA Mecha - Preparar ambiente
echo ================================================
echo   B1GZERAA MECHA - PREPARACAO AUTOMATICA
echo ================================================
echo.
where winget >nul 2>nul
if errorlevel 1 (
  echo ERRO: O winget nao foi encontrado.
  echo Abra a Microsoft Store e atualize o aplicativo Instalador de Aplicativos.
  pause
  exit /b 1
)
echo [1/2] Instalando Java JDK 17...
winget install --id EclipseAdoptium.Temurin.17.JDK -e --accept-package-agreements --accept-source-agreements
if errorlevel 1 echo Aviso: a instalacao do Java pode precisar de confirmacao ou ja estar instalada.
echo.
echo [2/2] Instalando Gradle...
winget install --id Gradle.Gradle -e --accept-package-agreements --accept-source-agreements
if errorlevel 1 echo Aviso: a instalacao do Gradle pode precisar de confirmacao ou ja estar instalada.
echo.
echo ================================================
echo ETAPA DE INSTALACAO CONCLUIDA
 echo Feche esta janela e abra-a novamente para atualizar o PATH.
echo Depois, execute 02_COMPILAR_MOD.bat nesta mesma pasta.
echo ================================================
pause
