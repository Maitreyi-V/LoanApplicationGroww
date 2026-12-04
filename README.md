# LoanApplicationGroww

A small loan application system built as two Spring Boot microservices:
users apply for a loan, and the system automatically approves or rejects it.

## Architecture

```
Client (Postman)
   │
   ▼
loan-application-service  (port 8080, DB: loan_db)
   │  REST call: GET /api/users/{id}
   ▼
user-service              (port 8081, DB: user_db)
```

- **user-service** owns everything about users (create, read, update, soft delete).
- **loan-application-service** owns loans. It checks that a user exists by calling user-service over HTTP (`UserClient`, built with `RestClient`).
- Each service has its **own database**; neither reads the other's tables.

## Tech stack

Java 21 · Spring Boot 4.1 · Spring Data JPA · MySQL · Lombok · Bean Validation · RestClient · JUnit 5 · MockMvc · Mockito · H2 (tests)

## Loan approval rules

A loan is **APPROVED** only if all three pass, otherwise **REJECTED**:

| Rule | Condition |
|---|---|
| Amount | ₹10,000 – ₹10,00,000 |
| Tenure | 6 – 60 months |
| Affordability | amount ÷ tenure ≤ 50% of monthly income |

## How to run

**Needs:** Java 21, MySQL 8 running on `localhost:3306`.

1. Create the MySQL users (databases are auto-created on startup):
   ```sql
   CREATE USER 'loan_user'@'localhost' IDENTIFIED BY '<password>';
   GRANT ALL PRIVILEGES ON loan_db.* TO 'loan_user'@'localhost';
   CREATE USER 'user_svc'@'localhost' IDENTIFIED BY '<password>';
   GRANT ALL PRIVILEGES ON user_db.* TO 'user_svc'@'localhost';
   ```
2. Set the `DB_PASSWORD` environment variable for each service to its MySQL user's password
   (`loan_user` for loan-application-service, `user_svc` for user-service).
   In IntelliJ: **Run Configuration → Environment variables**.
3. Start **user-service** (port 8081).
4. Start **loan-application-service** (port 8080).

## API

### user-service (8081)

| Method | Path | Success | Errors |
|---|---|---|---|
| POST | `/api/users` | 201 | 400, 409 |
| GET | `/api/users/{id}` | 200 | 404 |
| PUT | `/api/users/{id}` | 200 | 400, 404, 409 |
| DELETE | `/api/users/{id}` (soft delete) | 204 | 404 |

**`POST /api/users`**
```json
{ "name": "Meera", "email": "meera@test.com" }
```

### loan-application-service (8080)

| Method | Path | Success | Errors |
|---|---|---|---|
| POST | `/api/loans` | 201 (APPROVED / REJECTED) | 400, 404, 503 |
| GET | `/api/loans/{id}` | 200 | 404 |

**`POST /api/loans`**
```json
{ "userId": 1, "amount": 240000, "tenureMonths": 12, "monthlyIncome": 40000 }
```

## Error responses

All errors return the same JSON shape:

```json
{ "timestamp": "...", "status": 404, "error": "Not Found", "message": "User not found: 99" }
```

| Code | Meaning |
|---|---|
| 400 | Invalid request body (validation failed) |
| 404 | User or loan does not exist |
| 409 | Email already in use |
| 503 | user-service is down (loan service could not reach it) |

## Tests

Run all tests for a service from its folder:

```bash
./mvnw test
```

- Integration tests use `@SpringBootTest` + MockMvc against an in-memory H2 database.
- Loan tests replace `UserClient` with a Mockito mock (`@MockitoBean`), so they don't need user-service running.
