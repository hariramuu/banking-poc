# GitHub Push Script
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Push Banking POC to GitHub" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Get GitHub username
$username = Read-Host "Enter your GitHub username"
if ([string]::IsNullOrWhiteSpace($username)) {
    Write-Host "Username is required!" -ForegroundColor Red
    exit 1
}

# Get repository name
$repoName = Read-Host "Enter repository name (default: banking-poc)"
if ([string]::IsNullOrWhiteSpace($repoName)) {
    $repoName = "banking-poc"
}

Write-Host ""
Write-Host "Repository URL will be: https://github.com/$username/$repoName" -ForegroundColor Yellow
Write-Host ""

# Remove existing remote if placeholder
git remote remove origin 2>$null

# Add correct remote
$remoteUrl = "https://github.com/$username/$repoName.git"
Write-Host "Adding remote: $remoteUrl" -ForegroundColor Green
git remote add origin $remoteUrl

# Check if repository exists
Write-Host ""
Write-Host "Checking if repository exists..." -ForegroundColor Yellow
$checkResult = git ls-remote $remoteUrl 2>&1

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Repository not found or doesn't exist!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please create the repository first:" -ForegroundColor Yellow
    Write-Host "1. Go to: https://github.com/new" -ForegroundColor Cyan
    Write-Host "2. Repository name: $repoName" -ForegroundColor Cyan
    Write-Host "3. DO NOT initialize with README" -ForegroundColor Cyan
    Write-Host "4. Click 'Create repository'" -ForegroundColor Cyan
    Write-Host ""
    $continue = Read-Host "Press Enter after creating the repository, or 'q' to quit"
    if ($continue -eq 'q') {
        exit 1
    }
}

# Push to GitHub
Write-Host ""
Write-Host "Pushing to GitHub..." -ForegroundColor Green
Write-Host ""

git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "Success! Your code is on GitHub!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "Repository URL: https://github.com/$username/$repoName" -ForegroundColor Cyan
} else {
    Write-Host ""
    Write-Host "Push failed. Check the error above." -ForegroundColor Red
    Write-Host ""
    Write-Host "Common issues:" -ForegroundColor Yellow
    Write-Host "- Repository doesn't exist (create it first)" -ForegroundColor Yellow
    Write-Host "- Authentication required (use Personal Access Token)" -ForegroundColor Yellow
    Write-Host "- Wrong repository URL" -ForegroundColor Yellow
}

