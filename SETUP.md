# Enviro365 - Complete System Setup Guide

## Prerequisites

Before running the Enviro365 system, you need to install:
1. **Java 17+**
2. **Maven 3.6+**
3. **Node.js 16+ and npm**
4. **Git** (optional, for cloning repositories)

---

## Step 1: Install Java 17

### Windows

1. Download Java 17 from [Oracle Java SE Downloads](https://www.oracle.com/java/technologies/downloads/#java17)
   - Or use OpenJDK: [OpenJDK 17](https://jdk.java.net/17/)

2. Run the installer and follow the prompts

3. Verify installation:
   ```bash
   java -version
   ```
   Should show: `java version "17.x.x"`

4. Set JAVA_HOME environment variable:
   - Open System Properties → Environment Variables
   - Add new System Variable:
     - Variable name: `JAVA_HOME`
     - Variable value: `C:\Program Files\Java\jdk-17.x.x` (adjust path as needed)

5. Add to PATH:
   - Edit the existing `Path` variable
   - Add: `%JAVA_HOME%\bin`

---

## Step 2: Install Maven

### Windows

1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
   - Get the binary zip file (apache-maven-3.9.x-bin.zip)

2. Extract to a folder (e.g., `C:\Maven\`)

3. Set MAVEN_HOME environment variable:
   - Open System Properties → Environment Variables
   - Add new System Variable:
     - Variable name: `MAVEN_HOME`
     - Variable value: `C:\Maven\apache-maven-3.9.x`

4. Add to PATH:
   - Edit the existing `Path` variable
   - Add: `%MAVEN_HOME%\bin`

5. Verify installation:
   ```bash
   mvn -version
   ```
   Should show Maven version and Java version

---

## Step 3: Install Node.js and npm

### Windows

1. Download Node.js from [nodejs.org](https://nodejs.org/)
   - Use LTS version (16+ recommended)

2. Run the installer and follow the prompts
   - Ensure npm is selected for installation

3. Verify installation:
   ```bash
   node -version
   npm -version
   ```

---

## Step 4: Clone or Navigate to Project

```bash
# Navigate to the project directory
cd C:\Users\YourUsername\Enviro365
```

---

## Step 5: Install All Dependencies

### Option A: Using Makefile (Recommended)

```bash
make install
```

On Windows systems where `make` is not recognized, use the npm scripts instead:

```powershell
npm.cmd run install:all
npm.cmd run play
```

The `play` script starts the backend, API, and frontend in separate PowerShell windows and opens
the website at `http://localhost:5173`. It requires Node.js, Java 17, and Maven to be installed
and available on PATH.

### Option B: Manual Installation

**Backend:**
```bash
cd packages/backend
mvn clean install -DskipTests
cd ../..
```

**Frontend:**
```bash
cd packages/frontend
npm install
cd ../..
```

**API (Optional):**
```bash
cd packages/api
npm install
cd ../..
```

---

## Step 6: Run the Complete System

### Option A: All Services (Recommended)

```bash
make run-all
```

Windows alternative:

```powershell
npm.cmd run play
```

This starts:
- Backend on `http://localhost:8080`
- Frontend on `http://localhost:5173`
- API on `http://localhost:4000`

### Option B: Backend + Frontend Only

```bash
make run-dev
```

### Option C: Individual Services

**Backend:**
```bash
make run-backend
```
Visit: `http://localhost:8080`

**Frontend:**
```bash
make run-frontend
```
Visit: `http://localhost:5173`

---

## Accessing the Application

### Frontend (User Interface)
- **URL**: `http://localhost:5173`
- Login with username/password
- Register new investors
- View portfolio and manage withdrawals

### Backend API
- **Health Check**: `http://localhost:8080/api/health`
- **H2 Database Console**: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:enviro365db`
  - Username: `sa`
  - Password: (empty)

### Sample Test Data

Five sample investors are automatically created on first run:

1. **John Doe** (INV-ABC123DEF)
   - Employed, Credit Score: 750
   - Net Worth: R2M, Available: R800k

2. **Sarah Johnson** (INV-DEF456GHI)
   - Business Owner, Credit Score: 650
   - Net Worth: R1.5M, Available: R600k

3. **Michael Thompson** (INV-GHI789JKL)
   - Financial Advisor, Credit Score: 800
   - Net Worth: R5M, Available: R2M

4. **Lisa Anderson** (INV-JKL012MNO)
   - Student, Credit Score: 580 (REJECTED on withdrawal)
   - Net Worth: R500k, Available: R200k

5. **Robert Miller** (INV-MNO345PQR)
   - Retired (Age 69), Credit Score: 700
   - Net Worth: R2.5M, Available: R1M

---

## Useful Commands

### Build Commands
```bash
make build              # Build both backend and frontend
make build-backend      # Build backend only
make build-frontend     # Build frontend only
```

### Run Commands
```bash
make run-all           # Run all services
make run-dev           # Run backend + frontend
make run-backend       # Backend only
make run-frontend      # Frontend only
make run-api           # API server only
```

### Maintenance Commands
```bash
make clean             # Clean build artifacts
make test              # Run tests
make info              # Show system information
make docs              # Show API documentation
```

---

## Troubleshooting

### Port Already in Use

**Port 8080 (Backend):**
```bash
# Change in packages/backend/src/main/resources/application.properties
server.port=8081
```

**Port 5173 (Frontend):**
```bash
# Vite will automatically try next port (5174)
```

### Maven Build Fails

```bash
# Clear Maven cache
mvn clean

# Try again
mvn install -DskipTests
```

### Node/npm Issues

```bash
# Clear npm cache
npm cache clean --force

# Reinstall dependencies
npm install
```

### Backend Won't Start

1. Check Java installation: `java -version`
2. Check Maven installation: `mvn -version`
3. Check ports are free: Try different port in application.properties
4. Check application logs for detailed errors

### Frontend Won't Load

1. Check Node.js: `node -version`
2. Check npm: `npm -version`
3. Ensure backend is running first
4. Check browser console for errors

### H2 Database Issues

- H2 is in-memory, data is lost on restart
- For persistent database, modify `application.properties`:
  ```properties
  spring.datasource.url=jdbc:h2:file:./enviro365db
  ```

---

## Project Structure

```
Enviro365/
├── Makefile                    # Project automation commands
├── README.md                   # Project overview
├── package.json               # Root package config
│
├── packages/
│   ├── backend/               # Spring Boot Java backend
│   │   ├── pom.xml           # Maven configuration
│   │   ├── README.md         # Backend documentation
│   │   └── src/
│   │       └── main/java/com/enviro365/backend/
│   │           ├── controller/    # REST API endpoints
│   │           ├── service/       # Business logic
│   │           ├── model/         # Database entities
│   │           ├── repository/    # Data access
│   │           └── component/     # Components (DataInitializer)
│   │
│   ├── frontend/               # React + Vite frontend
│   │   ├── package.json
│   │   ├── vite.config.js
│   │   ├── README.md
│   │   └── src/
│   │       ├── main.jsx       # Main React component
│   │       └── styles.css     # Application styling
│   │
│   └── api/                   # Node.js API server
│       ├── package.json
│       └── README.md
```

---

## Testing the System

### 1. Backend Health Check
```bash
curl http://localhost:8080/api/health
```

Expected response:
```json
{"status":"ok","service":"Enviro365 Backend"}
```

### 2. Get Portfolio
```bash
curl http://localhost:8080/api/portfolio/INV-ABC123DEF
```

### 3. Process Withdrawal
```bash
curl -X POST http://localhost:8080/api/withdrawals \
  -H "Content-Type: application/json" \
  -d '{
    "investorId": "INV-ABC123DEF",
    "amount": 50000,
    "reason": "Test withdrawal",
    "durationMonths": 12
  }'
```

### 4. Export CSV
```bash
curl http://localhost:8080/api/export/withdrawal-history/INV-ABC123DEF > withdrawals.csv
```

---

## API Endpoints Reference

### Portfolio Management
- **GET** `/api/portfolio/{investorId}` - Get portfolio details
- **GET** `/api/health` - Check backend status

### Withdrawal Processing
- **POST** `/api/withdrawals` - Process withdrawal
- **GET** `/api/withdrawals/{investorId}` - Get withdrawal history
- **GET** `/api/withdrawals/statements/{investorId}` - Get statements
- **GET** `/api/export/withdrawal-history/{investorId}` - Export CSV

### Chatbot
- **POST** `/api/chatbot/profile-created` - Get welcome message
- **GET** `/api/chatbot/message` - Get chatbot response

---

## Next Steps

1. ✓ Install Java 17 and Maven
2. ✓ Install Node.js and npm
3. ✓ Run `make install` to install dependencies
4. ✓ Run `make run-all` to start the system
5. ✓ Open `http://localhost:5173` in your browser
6. ✓ Test with sample investors
7. ✓ Check H2 Console at `http://localhost:8080/h2-console`

---

## Support

For detailed documentation:
- Backend: See `packages/backend/README.md`
- Frontend: See `packages/frontend/README.md`
- API: See `packages/api/README.md`

For issues:
1. Check system requirements are installed
2. Verify all ports are available
3. Review terminal logs for error messages
4. Check individual package READMEs

---

**Ready to build amazing financial software with Enviro365! 🚀**
