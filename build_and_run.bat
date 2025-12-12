@echo off
echo ========================================
echo ТЕЛЕФОННЫЙ СПРАВОЧНИК - СБОРКА И ЗАПУСК
echo ========================================
echo.

REM 1. Очистка и компиляция
echo Компиляция проекта...
mvn clean compile

if %errorlevel% neq 0 (
    echo Ошибка компиляции!
    pause
    exit /b 1
)

REM 2. Создание JAR
echo Создание JAR файла...
mvn package -DskipTests

if %errorlevel% neq 0 (
    echo Ошибка создания JAR!
    pause
    exit /b 1
)

REM 3. Поиск JAR файла
echo Поиск JAR файла...
for %%i in (target\*.jar) do (
    echo Найден: %%i
    set JARFILE=%%i
    goto :found
)

:found
if "%JARFILE%"=="" (
    echo JAR файл не найден!
    pause
    exit /b 1
)

REM 4. Запуск
echo.
echo Запуск приложения: %JARFILE%
echo ========================================
java -jar "%JARFILE%"

echo.
if %errorlevel% neq 0 (
    echo Приложение завершилось с ошибкой: %errorlevel%
    pause
)