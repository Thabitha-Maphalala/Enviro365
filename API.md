# Enviro365 API Reference

Base URL (local development): `http://localhost:8080`

This document describes the REST endpoints exposed by the Spring Boot backend. All request/response
bodies are JSON unless otherwise noted.

> ⚠️ Some field names, types, and response shapes below are inferred from the project's known
> business rules and withdrawal flow. Verify each against the actual controller/DTO code and
> adjust as needed — this file should be treated as a living document, updated whenever an
> endpoint changes.

---

## 📋 Business rules

These rules are enforced by the backend and apply across the withdrawal-related endpoints below.
They're listed once here rather than repeated per-endpoint.

| Rule | Requirement |
| --- | --- |
| Retirement withdrawals | Only allowed if investor age > 65 |
| Available cash | Withdrawal amount must not exceed available cash |
| Balance cap | Withdrawal amount must not exceed 90% of balance |
| Employment status | User must be employed |
| Credit score | Must be ≥ 600 |

If a request fails validation, the response should explain which rule was violated (see
[Error responses](#-error-responses) below).

---

## Endpoints

### 1. Health check

```
GET /api/health
```

Checks whether the backend is running and reachable.

**Response `200 OK`**
```json
{
  "status": "UP"
}
```

---

### 2. Get investor portfolio

```
GET /api/portfolio/{investorId}
```

Retrieves the full portfolio for a given investor, including holdings, cash, net worth, and
credit score.

**Path parameters**

| Name | Type | Description |
| --- | --- | --- |
| `investorId` | string | Unique identifier for the investor |

**Response `200 OK`**
```json
{
  "investorId": "inv_12345",
  "portfolioValue": 152340.75,
  "cash": 8500.00,
  "netWorth": 210000.00,
  "creditScore": 680,
  "holdings": [
    {
      "assetName": "Global Equity Fund",
      "value": 90000.00,
      "riskLevel": "Medium"
    }
  ]
}
```

**Response `404 Not Found`** — investor does not exist.

---

### 3. Submit a withdrawal request

```
POST /api/withdrawals
```

Creates a new withdrawal request and validates it against the [business rules](#-business-rules)
before approval.

**Request body**
```json
{
  "investorId": "inv_12345",
  "amount": 5000.00,
  "reason": "Home renovation",
  "durationMonths": 6
}
```

| Field | Type | Description |
| --- | --- | --- |
| `investorId` | string | Investor submitting the request |
| `amount` | number | Amount requested for withdrawal |
| `reason` | string | Reason for the withdrawal |
| `durationMonths` | integer | Duration period associated with the withdrawal |

**Response `200 OK`** — request approved
```json
{
  "withdrawalId": "wd_98765",
  "status": "APPROVED",
  "amount": 5000.00,
  "processedAt": "2026-09-03T10:15:00Z"
}
```

**Response `400 Bad Request`** — request rejected by a business rule
```json
{
  "status": "REJECTED",
  "reason": "Withdrawal amount exceeds 90% of available balance"
}
```

See [Error responses](#-error-responses) for the full set of possible rejection reasons.

---

### 4. Get withdrawal history

```
GET /api/withdrawals/{investorId}
```

Retrieves the withdrawal history for a given investor.

**Path parameters**

| Name | Type | Description |
| --- | --- | --- |
| `investorId` | string | Unique identifier for the investor |

**Response `200 OK`**
```json
[
  {
    "withdrawalId": "wd_98765",
    "amount": 5000.00,
    "reason": "Home renovation",
    "durationMonths": 6,
    "status": "APPROVED",
    "processedAt": "2026-09-03T10:15:00Z"
  }
]
```

---

### 5. Export withdrawal history as CSV

```
GET /api/export/withdrawal-history/{investorId}
```

Exports the investor's full withdrawal history as a downloadable CSV file.

**Path parameters**

| Name | Type | Description |
| --- | --- | --- |
| `investorId` | string | Unique identifier for the investor |

**Response `200 OK`**
`Content-Type: text/csv` — a CSV file attachment containing the withdrawal history.

---

### 6. Chatbot profile-created message

```
POST /api/chatbot/profile-created
```

Returns a welcome message from the `365` assistant chatbot after a new investor profile is
created.

**Request body**
```json
{
  "investorId": "inv_12345",
  "firstName": "Thandiwe"
}
```

**Response `200 OK`**
```json
{
  "message": "Welcome to Enviro365, Thandiwe! Your investor profile has been created."
}
```

---

## ⚠️ Error responses

Common error shapes returned across endpoints:

**`400 Bad Request`** — validation or business rule failure
```json
{
  "status": "REJECTED",
  "reason": "<description of which rule failed>"
}
```

Possible reasons include:
- Investor is under 65 and not eligible for a retirement withdrawal
- Requested amount exceeds available cash
- Requested amount exceeds 90% of balance
- Investor is not employed
- Credit score is below 600

**`404 Not Found`** — investor or resource does not exist
```json
{
  "error": "Investor not found"
}
```

**`500 Internal Server Error`** — unexpected server-side failure
```json
{
  "error": "An unexpected error occurred"
}
```

---

## 🗄️ H2 Console

While the backend is running, the in-memory database can be inspected directly:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:enviro365db`
- User: `sa`
- Password: *(leave empty)*

---
