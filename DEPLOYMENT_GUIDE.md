# Deployment Guide - Multiple Options

## Option 1: GitHub Pages (Recommended - Free & Easy)

### Steps:

1. **Push your code to GitHub**:
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git branch -M main
   git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
   git push -u origin main
   ```

2. **Enable GitHub Pages**:
   - Go to your repository on GitHub
   - Click **Settings** → **Pages**
   - Under "Source", select **GitHub Actions**
   - The workflow will automatically deploy on push

3. **Set Environment Variables** (Optional):
   - Go to **Settings** → **Secrets and variables** → **Actions**
   - Add secrets:
     - `VITE_SYSTEM1_URL` = Your System 1 API URL
     - `VITE_SYSTEM2_URL` = Your System 2 API URL

4. **Your site will be available at**:
   `https://YOUR_USERNAME.github.io/YOUR_REPO/`

## Option 2: Vercel (Free - Requires Account)

1. Go to https://vercel.com
2. Sign up/Login with GitHub
3. Click **Add New Project**
4. Import your GitHub repository
5. Configure:
   - Framework: **Vite**
   - Root Directory: `ui-react`
   - Build Command: `npm run build`
   - Output Directory: `dist`
6. Add Environment Variables:
   - `VITE_SYSTEM1_URL`
   - `VITE_SYSTEM2_URL`
7. Click **Deploy**

## Option 3: Netlify (Free - Requires Account)

1. Go to https://app.netlify.com
2. Sign up/Login
3. Click **Add new site** → **Import an existing project**
4. Connect your Git repository
5. Configure:
   - Base directory: `ui-react`
   - Build command: `npm run build`
   - Publish directory: `ui-react/dist`
6. Add Environment Variables in Site settings
7. Deploy

## Option 4: Cloudflare Pages (Free - Requires Account)

1. Go to https://pages.cloudflare.com
2. Sign up/Login
3. Click **Create a project** → **Connect to Git**
4. Select your repository
5. Configure:
   - Framework preset: **Vite**
   - Build command: `npm run build`
   - Build output directory: `dist`
6. Add Environment Variables
7. Deploy

## Option 5: Render (Free - Requires Account)

1. Go to https://render.com
2. Sign up/Login
3. Click **New** → **Static Site**
4. Connect your repository
5. Configure:
   - Name: Your project name
   - Branch: `main`
   - Root Directory: `ui-react`
   - Build Command: `npm run build`
   - Publish Directory: `dist`
6. Add Environment Variables
7. Deploy

## Quick Deploy Script (Local Build)

If you just want to test locally or share the built files:

```bash
cd ui-react
npm run build
# The dist folder contains your built app
# You can upload dist/ folder contents to any static hosting
```

## Important Notes

⚠️ **Backend Services Required**: All frontend deployments require System 1 and System 2 backend APIs to be deployed separately.

### Backend Deployment Options:
- **Railway** (https://railway.app) - Free tier
- **Render** (https://render.com) - Free tier
- **Fly.io** (https://fly.io) - Free tier
- **Heroku** - Paid plans

Once backend is deployed, update the environment variables in your frontend deployment platform.


