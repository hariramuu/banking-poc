# Quick Deployment - No Authentication Required

## Easiest Option: Use GitHub Pages

### Step 1: Create GitHub Repository
1. Go to https://github.com/new
2. Create a new repository (e.g., `banking-poc-ui`)
3. Don't initialize with README

### Step 2: Push Your Code
```bash
cd C:\projects\poc
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/banking-poc-ui.git
git push -u origin main
```

### Step 3: Enable GitHub Pages
1. Go to your repository on GitHub
2. Click **Settings** → **Pages**
3. Under "Source", select **GitHub Actions**
4. The workflow will automatically run and deploy

### Step 4: Access Your Site
Your site will be live at:
`https://YOUR_USERNAME.github.io/banking-poc-ui/`

---

## Alternative: Deploy Built Files Manually

If you want to deploy without Git:

1. **Build the project**:
   ```bash
   cd ui-react
   npm run build
   ```

2. **Upload `dist` folder** to any static hosting:
   - **Netlify Drop**: https://app.netlify.com/drop (drag & drop dist folder)
   - **Cloudflare Pages**: Upload dist folder
   - **Any static hosting service**

---

## For Testing Without Backend

If you want to test the UI without backend APIs, you can:
1. Use mock data
2. Or deploy backend services first (Railway, Render, etc.)

---

## Need Help?

The deployment workflow is already configured in `.github/workflows/deploy.yml`. Just push to GitHub and it will deploy automatically!


