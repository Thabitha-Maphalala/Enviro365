# Enviro365 Backend - Spring Boot Application

## Overview
Enviro365 is a comprehensive investment portfolio management system built with Spring Boot 3.3.4. The backend provides REST APIs for managing investor portfolios, processing withdrawals, and exporting statements with advanced business rule validation.

## Technology Stack
- **Framework**: Spring Boot 3.3.4
- **Language**: Java 17
- **Database**: H2 (In-Memory)
- **Build Tool**: Maven
- **REST Architecture**: RESTful API design
- **CSV Export**: Apache Commons CSV

## Quick Start

```bash
mvn spring-boot:run
```

Backend runs on `http://localhost:8080`

## Features

### 1. Portfolio Management
- Retrieve detailed investor portfolio information
- View portfolio holdings (stocks and bonds)
- Track account balance and available cash
- Real-time portfolio value calculations

### 2. Withdrawal Processing
- Process withdrawal requests with comprehensive validation
- Calculate interest on withdrawals (7.4% annual rate)
- Track withdrawal history with detailed metrics
- Balance calculations and statements

### 3. Business Rules Validation
1. **Age Requirement**: Retirement withdrawals only allowed if age > 65
2. **Balance Limits**: Withdrawal amount cannot exceed available cash balance
3. **Withdrawal Ceiling**: Withdrawal amount cannot exceed 90% of available balance
4. **Employment Status**: Only employed individuals can make withdrawals
5. **Credit Score**: Minimum credit score of 600 required

### 4. Chatbot Integration ("Mr Penny")
- AI-powered financial assistant responses
- Profile creation confirmations
- Withdrawal approval/rejection messages with reasons
- Real-time user feedback

### 5. CSV Export Capabilities
- Export withdrawal history with detailed records
- Portfolio statements export
- Proper CSV formatting with headers
- Date and amount filtering

### 6. H2 Database
- In-memory database for development/testing
- Automatic schema generation with JPA
- H2 Console at `http://localhost:8080/h2-console`

## REST API Endpoints

### Portfolio Operations
```
GET /api/portfolio/{investorId}
- Retrieve investor portfolio details
```

### Withdrawal Operations
```
POST /api/withdrawals
- Process withdrawal request
- Body: { investorId, amount, reason, durationMonths }

GET /api/withdrawals/{investorId}
- Get withdrawal history

GET /api/export/withdrawal-history/{investorId}
- Export as CSV file
```

### Chatbot Operations
```
POST /api/chatbot/profile-created?investorName=John
- Get Mr Penny's profile creation message

GET /api/chatbot/message?message=hello
- Get chatbot response
```

### Health Check
```
GET /api/health
- Verify backend is running
```

## Database Access

**H2 Console:**
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:enviro365db`
- Username: `sa`
- Password: (empty)

## Running the Complete System

```bash
# All services
make run-all

# Backend + Frontend only
make run-dev

# Backend only
make run-backend
```

## Project Structure
```
src/main/java/com/enviro365/backend/
├── controller/       # REST Controllers
├── service/          # Business Logic
├── model/            # JPA Entities & DTOs
├── repository/       # Data Access
└── BackendApplication.java

src/main/resources/
└── application.properties
```

## Building for Production

```bash
mvn clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

## Key Classes

- **Investor**: Investor profile entity
- **Withdrawal**: Withdrawal transaction entity
- **InvestorService**: Portfolio management logic
- **WithdrawalService**: Withdrawal processing with validation
- **ChatbotService**: "Mr Penny" chatbot responses
- **PortfolioController**: REST endpoints

## Troubleshooting

**Port 8080 in use:**
```bash
# Change in application.properties
server.port=8081
```

**Build errors:**
```bash
mvn clean install -DskipTests
```

For more details, see the full README.md in this directory.

