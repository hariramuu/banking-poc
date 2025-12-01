# Netlify Deployment Guide

## Prerequisites

1. **Deploy Backend Services First**
   - System 1 and System 2 need to be deployed to a cloud service (Heroku, Railway, Render, etc.)
   - Note: The frontend requires the backend APIs to be accessible

2. **Get Backend API URLs**
   - Once deployed, you'll have URLs like:
     - System 1: `https://your-system1.herokuapp.com/api`
     - System 2: `https://your-system2.herokuapp.com/api`

## Deployment Steps

### Option 1: Deploy via Netlify CLI (Recommended)

1. **Install Netlify CLI** (if not already installed):
   ```bash
   npm install -g netlify-cli
   ```

2. **Login to Netlify**:
   ```bash
   netlify login
   ```

3. **Navigate to UI directory**:
   ```bash
   cd ui-react
   ```

4. **Initialize Netlify site**:
   ```bash
   netlify init
   ```
   - Choose "Create & configure a new site"
   - Choose your team
   - Site name (or leave blank for auto-generated)
   - Build command: `npm run build`
   - Directory to deploy: `dist`

5. **Set Environment Variables**:
   ```bash
   netlify env:set VITE_SYSTEM1_URL https://your-system1-url.com/api
   netlify env:set VITE_SYSTEM2_URL https://your-system2-url.com/api
   ```

6. **Deploy**:
   ```bash
   netlify deploy --prod
   ```

### Option 2: Deploy via Netlify Dashboard

1. **Push code to GitHub/GitLab/Bitbucket**

2. **Go to Netlify Dashboard**: https://app.netlify.com

3. **Click "Add new site" → "Import an existing project"**

4. **Connect your Git repository**

5. **Configure build settings**:
   - Build command: `npm run build`
   - Publish directory: `dist`
   - Base directory: `ui-react` (if repo root, or leave blank if deploying from ui-react folder)

6. **Set Environment Variables**:
   - Go to Site settings → Environment variables
   - Add:
     - `VITE_SYSTEM1_URL` = `https://your-system1-url.com/api`
     - `VITE_SYSTEM2_URL` = `https://your-system2-url.com/api`

7. **Deploy**

## Important Notes

⚠️ **Backend Services Required**: The React UI requires System 1 and System 2 to be deployed and accessible. Without them, the frontend will not function.

### Backend Deployment Options:

1. **Heroku** (Free tier available)
2. **Railway** (Free tier available)
3. **Render** (Free tier available)
4. **AWS/GCP/Azure** (Paid)

### Quick Backend Deployment (Heroku Example):

**System 2:**
```bash
cd system2
heroku create your-system2-name
git init
git add .
git commit -m "Initial commit"
git push heroku main
```

**System 1:**
```bash
cd system1
heroku create your-system1-name
# Update application.properties with System 2 URL
heroku config:set SYSTEM2_URL=https://your-system2-name.herokuapp.com/api/process
git init
git add .
git commit -m "Initial commit"
git push heroku main
```

## Testing the Deployment

After deployment, visit your Netlify URL and test:
1. Customer login with card `4123456789012345` and PIN `1234`
2. Super Admin login with password `admin123`

## Troubleshooting

- **CORS Errors**: Ensure backend services have CORS enabled (already configured in the code)
- **API Not Found**: Check environment variables are set correctly in Netlify
- **Build Fails**: Check Netlify build logs for errors


