<div align="center">
  <h1>🌱 Enviro365</h1>
  <p>
    <strong>Smart Investor Portfolio & Withdrawal Platform</strong>
  </p>
  <p>
    <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring%20Boot-3.3.4-6DB33F?style=for-the-badge&logo=springboot" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge&logo=react" alt="React" />
    <img src="https://img.shields.io/badge/Vite-5-646CFF?style=for-the-badge&logo=vite" alt="Vite" />
    <img src="https://img.shields.io/badge/H2-Database-FF7F50?style=for-the-badge&logo=h2" alt="H2" />
  </p>
</div>

<div align="center">
  <p>
    <span style="color:#2e8b57; font-weight:bold;">🚀 Invest smarter</span>
    <span style="color:#1f5f3d; font-weight:bold;"> • </span>
    <span style="color:#2e8b57; font-weight:bold;">📊 Track your portfolio</span>
    <span style="color:#1f5f3d; font-weight:bold;"> • </span>
    <span style="color:#2e8b57; font-weight:bold;">💸 Manage withdrawals securely</span>
  </p>
</div>

## ✨ Overview

Enviro365 is a full-stack investor platform designed to help users:

- view their portfolio and holdings
- understand their balance and account position
- create a username and generated password during registration
- create withdrawal requests
- receive age-based withdrawal restrictions and retirement reminders
- receive validation feedback based on business rules
- export financial statements in CSV format
- get guided financial support from the `365` assistant chatbox

This system combines a modern React frontend with a Spring Boot backend and an in-memory H2 database, making it practical for demos, testing, and further product development.

---

## 🧭 How the system works

### 1. Login and registration
Users start on the login screen. From there they can:

- log in with an existing account
- create a new investor profile
- complete a multi-step registration form

During registration, the user enters personal and financial information such as:

- username and generated password, which can be edited before submission
- first name and surname
- date of birth, used to calculate age
- South African ID number
- email and phone number
- address and occupation
- financial goals and risk preferences
- credit score and net worth

Once the form is completed, the dashboard loads with the user's profile and portfolio details.

The password must contain at least one letter and one number. User credentials are required for
future logins during the current application session. An unknown username displays
`User does not exist, create account`.

### 2. Portfolio dashboard
After login or registration, the dashboard provides:

- summary metrics for portfolio value, cash, net worth, and credit score
- a `Menu` button for `Personal Information`, `Portfolio Overview`, `Withdrawal Form`, and
  `Learn More About Investments`
- personal information including date of birth and calculated age
- portfolio holdings and asset values
- investment descriptions and risk guidance
- withdrawal history and CSV export options

The dashboard is designed to reflect the actual information entered by the user, not placeholder data.

### 3. Withdrawal request flow
From the dashboard the user can submit a withdrawal request by entering:

- amount to withdraw
- reason for withdrawal
- duration period

The backend validates the request before approving it. If the request fails, the system explains why.

Frontend age rules also prevent users under 21 from submitting withdrawals. Users aged 60 to 64
receive a chat reminder that retirement at 65 is approaching.

### 4. Business rules
The withdrawal process checks the following:

- ✅ age rules for retirement withdrawals
- ✅ available cash must be enough for the requested amount
- ✅ amount cannot exceed 90% of the balance
- ✅ user must be employed
- ✅ credit score must be at least 600

If validation fails, the user sees a clear rejection message from the system and from `365`.

### 5. Export statements
Users can export their withdrawal history or statements as CSV files for reporting or record keeping.

### 6. `365` assistant chatbox
The `365 ☎️` chatbox sends welcome messages, reports withdrawal activity, confirms navigation,
provides Help instructions, sends birthday and retirement reminders, and offers investment tips.

---

## 🖱️ Which buttons to use

Here is the main flow a user should follow:

### On the login screen
- Click `Create Account` to register a new investor
- Or enter your username and password and click `Login`

### During registration
- Enter a username and date of birth
- Click `Generate Password`, or edit the generated password. It must contain letters and numbers.
- Click `Next Page` to move to financial information
- Click `Complete Registration` to finish the account setup
- After completion, a welcome message appears in `365`

### On the dashboard
- Click `Menu` and choose the section you want to view
- Use `Portfolio Overview` to inspect holdings and values
- Use `Withdrawal Form` to submit an eligible request
- Open `365 ☎️` for Help, investment tips, and activity messages

### For statements
- Click the export button in the dashboard or withdrawal section
- Save the CSV file to your system

### For assistant support
- Open the `365 ☎️` chatbox
- Click `Help` for navigation instructions
- Ask about investments, portfolios, or withdrawals
- Read automatic guidance after profile, login, navigation, and withdrawal actions

---

## 🚀 Quick start

### Prerequisites

- Java 17+
- Maven 3.6+
- Node.js 18+
- npm

### Run the project

```bash
# install dependencies
make install

# run the complete system and open the website
make play
```

`make play` starts the Spring Boot backend, Node API, and Vite frontend, then opens
`http://localhost:5173` in the default browser. Press `Ctrl+C` in the terminal to stop all
services. If the browser cannot be opened automatically, visit the URL manually.

### Windows without Make

If `make` is not recognized, use the npm launcher instead:

```powershell
npm.cmd run install:all
npm.cmd run play
```

`npm.cmd run play` runs the Windows PowerShell launcher in `scripts/play.ps1`, opens the website,
and starts the backend, API, and frontend in separate service windows. Press Enter in the launcher
window to stop the services. Java 17, Maven, and Node.js must be installed and available on PATH.

To start the services without opening a browser, use:

```bash
make run-all
```

Alternatively:

```bash
cd packages/backend
mvn spring-boot:run

cd packages/frontend
npm install
npm run dev
```

---

## 🧱 Project structure

```text
Enviro365/
├── README.md
├── SETUP.md
├── reference.md
├── Makefile
├── package.json
├── packages/
│   ├── backend/
│   │   ├── pom.xml
│   │   ├── README.md
│   │   └── src/
│   ├── frontend/
│   │   ├── package.json
│   │   ├── vite.config.js
│   │   └── src/
│   └── api/
│       ├── package.json
│       └── src/
└── ...
```

---

## 🔧 Main technologies used

- Java 17 + Spring Boot 3.3.4
- React 18 + Vite
- H2 in-memory database
- Maven for backend build
- CSV export for financial reporting
- REST APIs for portfolio and withdrawal communication

---

## 📌 What this system helps with

- manage investor portfolios
- validate withdrawal requests before approval
- protect users from invalid financial actions
- improve decision-making with guided business rules
- give clear financial reporting and export options

---

## 💡 Best user experience flow

1. Register as an investor
2. Review your profile and portfolio dashboard
3. Submit a withdrawal request
4. Read the validation result or approval message
5. Download the CSV report if needed
6. Use the `365 ☎️` assistant for support

---

## 📣 Project purpose

Enviro365 was built to combine financial visibility, portfolio tracking, and withdrawal governance in a simple and user-friendly experience. It is suitable for onboarding users, testing investment workflows, and demonstrating how a modern fintech system can combine core business logic with an accessible interface.

---

<div align="center">
  <h2>✅ Built for smarter investing</h2>
  <p><strong>Enviro365</strong> helps users manage portfolios with confidence, clarity, and control.</p>
</div>
