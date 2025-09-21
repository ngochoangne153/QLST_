@echo off
echo ========================================
echo    DON DEP DU AN
echo ========================================
echo.

echo Dang xoa tat ca file .class...
del /s /q build\*.class 2>nul
del /s /q java\*.class 2>nul

echo Dang xoa file tam thoi...
del /q *.tmp 2>nul
del /q *.log 2>nul
del /q *.bak 2>nul

echo.
echo ========================================
echo    DA DON DEP XONG!
echo ========================================
echo.
echo De bien dich lai: compile_all.bat
echo De chay ung dung: run_app.bat
echo.

pause
