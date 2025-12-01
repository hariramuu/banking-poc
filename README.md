# Simplified Banking System – POC

A full-stack banking system proof-of-concept with two backend services (System 1 & System 2) and a React frontend.

## 📋 Project Overview

This project implements a simplified banking system with:
- **System 1**: Transaction gateway that validates and routes transactions
- **System 2**: Core banking system with card validation, PIN hashing, and balance operations
- **React UI**: Customer and Super Admin dashboards

## 🏗️ Architecture

```
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│  React UI   │ ──────> │  System 1   │ ──────> │  System 2   │
│  (Port 3001)│         │ (Port 8080) │         │ (Port 8081) │
└─────────────┘         └─────────────┘         └─────────────┘
                              │                        │
                              │                        │
                              └────────> H2 Database <─┘
```

## 🚀 Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Node.js 16+ and npm
- Git

### Step 1: Start System 2 (Core Banking)

```bash
cd system2
mvn clean install
mvn spring-boot:run
```

System 2 will start on **http://localhost:8081**

- H2 Console: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:bankingdb`
  - Username: `sa`
  - Password: (empty)

### Step 2: Start System 1 (Transaction Gateway)

```bash
cd system1
mvn clean install
mvn spring-boot:run
```

System 1 will start on **http://localhost:8080**

### Step 3: Start React UI

```bash
cd ui-react
npm install
npm run dev
```

React UI will start on **http://localhost:3001**

## 🔐 Default Credentials

### Customer Login

| Card Number | PIN | Balance |
|------------|-----|---------|
| 4123456789012345 | 1234 | $5000.00 |
| 4234567890123456 | 4321 | $2000.00 |

### Super Admin Login

- **Password**: `admin123`

## 📡 API Endpoints

### System 1 (Port 8080)

#### Process Transaction
```http
POST /api/transaction
Content-Type: application/json

{
  "cardNumber": "4123456789012345",
  "pin": "1234",
  "amount": 100.0,
  "type": "withdraw"
}
```

**Response:**
```json
{
  "status": "success",
  "reason": "Withdrawal successful",
  "balance": 4900.0
}
```

### System 2 (Port 8081)

#### Process Transaction (Internal)
```http
POST /api/process
Content-Type: application/json

{
  "cardNumber": "4123456789012345",
  "pin": "1234",
  "amount": 100.0,
  "type": "withdraw"
}
```

#### Customer Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "cardNumber": "4123456789012345",
  "pin": "1234"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "balance": 5000.0
}
```

#### Get All Transactions (Super Admin)
```http
GET /api/transactions
```

#### Get Transactions by Card (Customer)
```http
GET /api/transactions/{cardNumber}
```

## 🧪 Test Cases

### Using cURL

#### 1. Valid Withdrawal
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "4123456789012345",
    "pin": "1234",
    "amount": 100.0,
    "type": "withdraw"
  }'
```

**Expected Response:**
```json
{
  "status": "success",
  "reason": "Withdrawal successful",
  "balance": 4900.0
}
```

#### 2. Valid Top-up
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "4123456789012345",
    "pin": "1234",
    "amount": 500.0,
    "type": "topup"
  }'
```

**Expected Response:**
```json
{
  "status": "success",
  "reason": "Top-up successful",
  "balance": 5500.0
}
```

#### 3. Invalid PIN
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "4123456789012345",
    "pin": "9999",
    "amount": 100.0,
    "type": "withdraw"
  }'
```

**Expected Response:**
```json
{
  "status": "declined",
  "reason": "Invalid PIN",
  "balance": 5000.0
}
```

#### 4. Invalid Card
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "9999999999999999",
    "pin": "1234",
    "amount": 100.0,
    "type": "withdraw"
  }'
```

**Expected Response:**
```json
{
  "status": "declined",
  "reason": "Card not found",
  "balance": null
}
```

#### 5. Unsupported Card Range (Not starting with "4")
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "5123456789012345",
    "pin": "1234",
    "amount": 100.0,
    "type": "withdraw"
  }'
```

**Expected Response:**
```json
{
  "status": "declined",
  "reason": "Card range not supported",
  "balance": null
}
```

#### 6. Insufficient Balance
```bash
curl -X POST http://localhost:8080/api/transaction \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "4234567890123456",
    "pin": "4321",
    "amount": 10000.0,
    "type": "withdraw"
  }'
```

**Expected Response:**
```json
{
  "status": "declined",
  "reason": "Insufficient balance",
  "balance": 2000.0
}
```

#### 7. Customer Login
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "cardNumber": "4123456789012345",
    "pin": "1234"
  }'
```

#### 8. Get All Transactions (Super Admin)
```bash
curl http://localhost:8081/api/transactions
```

#### 9. Get Customer Transactions
```bash
curl http://localhost:8081/api/transactions/4123456789012345
```

## 🛡️ Security Features

### PIN Hashing
- All PINs are hashed using **SHA-256** before storage
- Plain PINs are **never** stored in the database
- Plain PINs are **never** logged
- PIN verification compares SHA-256 hash of input with stored hash

### Implementation
```java
// Hashing PIN
String pinHash = PinHasher.hashPin("1234");
// Result: "03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4"

// Verifying PIN
boolean isValid = PinHasher.verifyPin("1234", storedHash);
```

## 📊 Database Schema

### Cards Table
```sql
CREATE TABLE cards (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    card_number VARCHAR(16) UNIQUE NOT NULL,
    pin_hash VARCHAR(64) NOT NULL,
    balance DOUBLE NOT NULL
);
```

### Transactions Table
```sql
CREATE TABLE transactions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    card_number VARCHAR(16) NOT NULL,
    amount DOUBLE NOT NULL,
    type VARCHAR(10) NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    status VARCHAR(10) NOT NULL
);
```

### Seed Data
The system automatically seeds two cards on startup:
- Card: `4123456789012345`, PIN: `1234`, Balance: `5000.0`
- Card: `4234567890123456`, PIN: `4321`, Balance: `2000.0`

## 🎨 UI Features

### Customer Dashboard
- View current balance
- View transaction history (own transactions only)
- Top-up account form
- Real-time balance updates

### Super Admin Dashboard
- View all transactions across all cards
- Auto-refresh every 5 seconds
- Transaction details: ID, Card Number, Date/Time, Type, Amount, Status

## 🔧 Configuration

### System 1 Configuration
File: `system1/src/main/resources/application.properties`
```properties
server.port=8080
system2.url=http://localhost:8081/api/process
```

### System 2 Configuration
File: `system2/src/main/resources/application.properties`
```properties
server.port=8081
spring.datasource.url=jdbc:h2:mem:bankingdb
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### React UI Configuration
File: `ui-react/src/services/api.js`
```javascript
const SYSTEM1_URL = 'http://localhost:8080/api'
const SYSTEM2_URL = 'http://localhost:8081/api'
```

## 📁 Project Structure

```
project-root/
├── system1/                    # Transaction Gateway
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/paytabs/system1/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── dto/
│   │   │   │   └── config/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
├── system2/                    # Core Banking
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/paytabs/system2/
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── entity/
│   │   │   │   ├── dto/
│   │   │   │   ├── util/
│   │   │   │   └── config/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
├── ui-react/                   # React Frontend
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   └── App.jsx
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## 🧪 Testing Checklist

- [x] Valid withdrawal transaction
- [x] Valid top-up transaction
- [x] Invalid PIN rejection
- [x] Invalid card rejection
- [x] Unsupported card range (not starting with "4")
- [x] Insufficient balance rejection
- [x] Super Admin views all transactions
- [x] Customer views only own transactions
- [x] PIN hashing and verification
- [x] Balance updates correctly
- [x] Transaction logging

## 🐛 Troubleshooting

### System 2 not starting
- Ensure port 8081 is not in use
- Check Java version: `java -version` (should be 17+)

### System 1 cannot connect to System 2
- Ensure System 2 is running first
- Check `system2.url` in System 1's `application.properties`

### React UI cannot connect to backend
- Ensure both System 1 and System 2 are running
- Check CORS settings (already enabled in controllers)
- Verify API URLs in `ui-react/src/services/api.js`

### H2 Console not accessible
- Ensure System 2 is running
- Access: http://localhost:8081/h2-console
- Use JDBC URL: `jdbc:h2:mem:bankingdb`

## 📝 Notes

- This is a **Proof of Concept** (POC) project
- PINs are stored temporarily in React state for transaction processing (not production-ready)
- H2 database is in-memory and resets on restart
- No authentication tokens/JWT (simplified for POC)
- Super Admin password is hardcoded

## 👨‍💻 Development

### Building from Source

```bash
# Build System 1
cd system1 && mvn clean package

# Build System 2
cd system2 && mvn clean package

# Build React UI
cd ui-react && npm run build
```

### Running Tests

```bash
# System 1 tests
cd system1 && mvn test

# System 2 tests
cd system2 && mvn test
```

## 📄 License

This is a POC project for assignment purposes.

---

**Built with:**
- Spring Boot 3.2.0
- Java 17
- React 18
- H2 Database
- Maven
- Vite
