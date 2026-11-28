@echo off
chcp 65001 >nul
title B1GZERAA Mecha - Compilar
echo ================================================
echo   B1GZERAA MECHA - COMPILACAO
echo ================================================
echo.
where java >nul 2>nul
if errorlevel 1 (
  echo Java nao encontrado. Execute primeiro 01_PREPARAR_AMBIENTE.bat.
  pause
  exit /b 1
)
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle nao encontrado. Execute primeiro 01_PREPARAR_AMBIENTE.bat,
  echo feche e abra a janela novamente e tente outra vez.
  pause
  exit /b 1
)
echo Versao do Java:
java -version
echo.
echo Verificando se o Java e 17...
java -version 2>&1 | findstr /C:"version \"17" >nul
if errorlevel 1 (
  echo AVISO: O Java ativo pode nao ser o 17. Configure JAVA_HOME para o JDK 17.
  echo O Forge 1.20.1 precisa de Java 17.
  pause
  exit /b 1
)
echo.
echo Iniciando compilacao. Na primeira vez, o Gradle baixara dependencias da internet...
gradle build
if errorlevel 1 (
  echo.
  echo A compilacao falhou. Tire uma foto desta janela e envie no ChatGPT.
  pause
  exit /b 1
)
echo.
echo SUCESSO! Procure o arquivo JAR em build\libs\
explorer build\libs
pause
