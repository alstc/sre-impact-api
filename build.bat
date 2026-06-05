@echo off
echo Building SRE Impact API...
call mvn clean package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo Build successful!
    echo To run the application:
    echo   mvn spring-boot:run
    echo.
    echo Or using JAR:
    echo   java -jar target\sre-impact-api-1.0.0.jar
) else (
    echo Build failed!
    exit /b 1
)
