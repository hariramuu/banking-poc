# Git Commands to Push Project to GitHub

## Step-by-Step Instructions

### Step 1: Check Git Status
```bash
cd C:\projects\poc
git status
```

### Step 2: Initialize Git Repository (if not already done)
```bash
git init
```

### Step 3: Rename Branch to Main (if needed)
```bash
git branch -M main
```

### Step 4: Add All Files
```bash
git add .
```

### Step 5: Create Initial Commit
```bash
git commit -m "Initial commit: Simplified Banking System POC - System 1, System 2, and React UI"
```

### Step 6: Create Repository on GitHub
1. Go to https://github.com/new
2. Repository name: `banking-poc` (or any name you prefer)
3. Description: "Simplified Banking System POC"
4. Choose Public or Private
5. **DO NOT** initialize with README, .gitignore, or license (we already have these)
6. Click **Create repository**

### Step 7: Add GitHub Remote
Replace `YOUR_USERNAME` with your GitHub username:
```bash
git remote add origin https://github.com/YOUR_USERNAME/banking-poc.git
```

### Step 8: Push to GitHub
```bash
git push -u origin main
```

---

## Complete Command Sequence (Copy & Paste)

```bash
# Navigate to project directory
cd C:\projects\poc

# Initialize git (if not done)
git init

# Rename branch to main
git branch -M main

# Add all files
git add .

# Commit
git commit -m "Initial commit: Simplified Banking System POC - System 1, System 2, and React UI"

# Add remote (REPLACE YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/banking-poc.git

# Push to GitHub
git push -u origin main
```

---

## If You Already Have a GitHub Repository

If you already created the repository on GitHub, use these commands:

```bash
cd C:\projects\poc
git init
git branch -M main
git add .
git commit -m "Initial commit: Simplified Banking System POC"
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
git push -u origin main
```

---

## Troubleshooting

### If "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/banking-poc.git
```

### If you need to authenticate
GitHub may ask for credentials. Use one of these:

**Option 1: Personal Access Token**
1. Go to GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Generate new token with `repo` permissions
3. Use token as password when prompted

**Option 2: GitHub CLI**
```bash
gh auth login
```

**Option 3: SSH (Recommended for future)**
```bash
# Generate SSH key
ssh-keygen -t ed25519 -C "your_email@example.com"

# Add to GitHub: Settings → SSH and GPG keys → New SSH key
# Copy public key from: C:\Users\YourUsername\.ssh\id_ed25519.pub

# Then use SSH URL:
git remote set-url origin git@github.com:YOUR_USERNAME/banking-poc.git
```

### If push is rejected
```bash
# Pull first (if repository has files)
git pull origin main --allow-unrelated-histories

# Then push
git push -u origin main
```

---

## Verify Upload

After pushing, check your GitHub repository:
- Go to: `https://github.com/YOUR_USERNAME/banking-poc`
- You should see all your files:
  - `system1/`
  - `system2/`
  - `ui-react/`
  - `README.md`
  - etc.

---

## Quick Reference

| Command | Description |
|---------|-------------|
| `git init` | Initialize git repository |
| `git status` | Check current status |
| `git add .` | Stage all files |
| `git commit -m "message"` | Commit changes |
| `git branch -M main` | Rename branch to main |
| `git remote add origin URL` | Add GitHub remote |
| `git push -u origin main` | Push to GitHub |
| `git remote -v` | View remote URLs |
| `git log` | View commit history |

---

## Next Steps After Pushing

1. **Enable GitHub Pages** (for UI deployment):
   - Go to repository → Settings → Pages
   - Source: GitHub Actions
   - Your UI will deploy automatically

2. **Set up Environment Variables** (if deploying):
   - Go to repository → Settings → Secrets and variables → Actions
   - Add: `VITE_SYSTEM1_URL` and `VITE_SYSTEM2_URL`

3. **Share your repository**:
   - Repository URL: `https://github.com/YOUR_USERNAME/banking-poc`

