@echo off
echo ========================================
echo GitHub Push Script for Banking POC
echo ========================================
echo.

REM Navigate to project directory
cd /d C:\projects\poc

echo Step 1: Checking git status...
git status
echo.

echo Step 2: Adding all files...
git add .
echo.

echo Step 3: Creating commit...
git commit -m "Initial commit: Simplified Banking System POC - System 1, System 2, and React UI"
echo.

echo Step 4: Renaming branch to main...
git branch -M main
echo.

echo ========================================
echo IMPORTANT: Next Steps
echo ========================================
echo.
echo 1. Create a repository on GitHub:
echo    - Go to: https://github.com/new
echo    - Repository name: banking-poc
echo    - DO NOT initialize with README
echo    - Click Create repository
echo.
echo 2. Replace YOUR_USERNAME in the command below:
echo    git remote add origin https://github.com/YOUR_USERNAME/banking-poc.git
echo.
echo 3. Push to GitHub:
echo    git push -u origin main
echo.
echo ========================================
pause

