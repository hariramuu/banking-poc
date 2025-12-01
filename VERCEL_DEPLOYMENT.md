# Vercel Deployment Guide

## Quick Deploy via Vercel CLI

### Step 1: Install Vercel CLI
```bash
npm install -g vercel
```

### Step 2: Deploy
```bash
cd ui-react
vercel
```

Follow the prompts:
- Set up and deploy? **Yes**
- Which scope? Choose your account
- Link to existing project? **No**
- Project name? (Press Enter for default or enter a name)
- Directory? **./** (current directory)
- Override settings? **No**

### Step 3: Deploy to Production
```bash
vercel --prod
```

## Deploy via Vercel Dashboard (Alternative)

1. Go to https://vercel.com and sign up/login
2. Click "Add New Project"
3. Import your Git repository (GitHub/GitLab/Bitbucket)
4. Configure:
   - Framework Preset: **Vite**
   - Root Directory: `ui-react` (if repo root) or leave blank
   - Build Command: `npm run build`
   - Output Directory: `dist`
5. Add Environment Variables:
   - `VITE_SYSTEM1_URL` = Your System 1 API URL
   - `VITE_SYSTEM2_URL` = Your System 2 API URL
6. Click "Deploy"

## Important Notes

⚠️ **Backend Services Required**: The React UI requires System 1 and System 2 backend APIs to be deployed and accessible.

### Backend Deployment Options:
- **Railway** (https://railway.app) - Free tier available
- **Render** (https://render.com) - Free tier available  
- **Fly.io** (https://fly.io) - Free tier available
- **Heroku** - Paid plans only now

Once you have backend URLs, set them as environment variables in Vercel.


