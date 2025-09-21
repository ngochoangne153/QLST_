@echo off
echo ========================================
echo    COMPILE ALL JAVA FILES
echo ========================================
echo.

cd java
echo Dang compile tat ca file Java...

javac -cp ".;../libs/mssql-jdbc.jar" -d ../build com/supermarket/models/*.java
javac -cp ".;../libs/mssql-jdbc.jar" -d ../build com/supermarket/interfaces/*.java
javac -cp ".;../libs/mssql-jdbc.jar" -d ../build com/supermarket/utils/*.java
javac -cp ".;../libs/mssql-jdbc.jar" -d ../build com/supermarket/services/*.java
javac -cp ".;../libs/mssql-jdbc.jar" -d ../build com/supermarket/app/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo    COMPILE THANH CONG!
    echo ========================================
    echo.
    echo De chay ung dung, su dung: run_app.bat
) else (
    echo.
    echo ========================================
    echo    CO LOI KHI COMPILE!
    echo ========================================
)

pause
