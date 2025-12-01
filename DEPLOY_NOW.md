# 🚀 Quick Deployment Guide

## Option 1: GitHub Pages (Easiest - Already Configured!)

### Steps:

1. **Go to your GitHub repository**:
   https://github.com/hariramuu/banking-poc

2. **Enable GitHub Pages**:
   - Click **Settings** (top menu)
   - Scroll down to **Pages** (left sidebar)
   - Under **Source**, select **GitHub Actions**
   - The workflow will automatically deploy!

3. **Trigger Deployment**:
   - Go to **Actions** tab
   - Click **Deploy to GitHub Pages** workflow
   - Click **Run workflow** → **Run workflow**
   - Wait for deployment to complete (2-3 minutes)

4. **Your site will be live at**:
   `https://hariramuu.github.io/banking-poc/`

---

## Option 2: Vercel (Fast & Free)

1. **Go to**: https://vercel.com
2. **Sign up/Login** with GitHub
3. **Click "Add New Project"**
4. **Import** your repository: `hariramuu/banking-poc`
5. **Configure**:
   - Framework Preset: **Vite**
   - Root Directory: `ui-react`
   - Build Command: `npm run build`
   - Output Directory: `dist`
6. **Click "Deploy"**
7. **Your site will be live in 1-2 minutes!**

---

## Option 3: Netlify (Free)

1. **Go to**: https://app.netlify.com
2. **Sign up/Login** with GitHub
3. **Click "Add new site"** → **Import an existing project**
4. **Connect** your GitHub repository
5. **Configure**:
   - Base directory: `ui-react`
   - Build command: `npm run build`
   - Publish directory: `ui-react/dist`
6. **Click "Deploy site"**

---

## ⚠️ Important Note

**Backend APIs Required**: The UI needs System 1 and System 2 to be deployed separately.

### Deploy Backend Services:

**Option A: Railway** (https://railway.app - Free tier)
- Deploy System 2 first
- Then deploy System 1
- Update environment variables in frontend

**Option B: Render** (https://render.com - Free tier)
- Similar process

Once backend is deployed, update these in your frontend deployment:
- `VITE_SYSTEM1_URL`
- `VITE_SYSTEM2_URL`

---

## 🎯 Recommended: GitHub Pages

Since the workflow is already configured, just enable it in Settings → Pages!

