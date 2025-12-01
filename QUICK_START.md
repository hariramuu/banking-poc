# Quick Start Guide

## ⚠️ Important Note
Before running, please fix the XML tag in both `pom.xml` files:
- Change `<n>` to `<name>` on line 18 in both `system1/pom.xml` and `system2/pom.xml`

## Start Order

1. **Start System 2** (Core Banking - Port 8081)
   ```bash
   cd system2
   mvn spring-boot:run
   ```

2. **Start System 1** (Gateway - Port 8080)
   ```bash
   cd system1
   mvn spring-boot:run
   ```

3. **Start React UI** (Port 3001)
   ```bash
   cd ui-react
   npm install
   npm run dev
   ```

## Test Credentials

**Customer:**
- Card: `4123456789012345`, PIN: `1234`
- Card: `4234567890123456`, PIN: `4321`

**Super Admin:**
- Password: `admin123`

## Verify Installation

1. Open http://localhost:3001
2. Login as customer with card `4123456789012345` and PIN `1234`
3. You should see balance of $5000.00
