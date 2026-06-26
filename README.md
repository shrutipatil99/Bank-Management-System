# Bank Management System

A desktop banking application built with Java, Swing, JDBC, and Oracle Database. Simulates core ATM/banking operations — account signup, login, deposits, withdrawals, balance inquiry, mini statements, and PIN management.

## Screenshots

### Login Screen
![Login Screen](screenshots/login.png)

### Signup
![Signup Screen](screenshots/signup.png)

### Transactions Menu
![Transactions Menu](screenshots/dashboard.png)

### Deposit
![Deposit](screenshots/deposit.png)

### Pin Change
![Pin Change](screenshots/pinchange.png)

## Features

- **Multi-step account signup** — personal details, KYC information, and card/PIN setup collected across three linked forms
- **Secure login** — PIN is hashed (SHA-256) before being checked against the database; raw PINs are never stored or compared
- **Core banking operations**
  - Deposit
  - Withdrawal
  - Fast Cash (quick preset withdrawal amounts)
  - Mini Statement (recent transaction history)
  - Balance Inquiry
  - PIN Change
- **Login attempt limiting** — account login disables after repeated failed attempts

## Tech Stack

- **Language:** Java (Core Java, Swing for GUI)
- **Database:** Oracle Database (tested on Oracle 21c XE)
- **Connectivity:** JDBC (no ORM/Hibernate — schema is managed manually via SQL scripts)
- **Hashing:** SHA-256 for PIN storage

## Security Notes

- Database credentials are read from **environment variables** (`DB_URL`, `DB_USER`, `DB_PASSWORD`) — no credentials are hardcoded in source code
- PINs are hashed before storage and before every login/comparison check
- Login queries use `PreparedStatement` to prevent SQL injection

## Project Setup

### Prerequisites
- JDK 8 or above
- Eclipse (or any Java IDE)
- Oracle Database (XE or higher) with Oracle JDBC driver (`ojdbc`) on the classpath

### 1. Database Setup
Run the schema script on your Oracle database before launching the app:

```
database/schema.sql

```
This creates all required tables (`signup`, `signuptwo`, `signupthree`, `login`, `bank`) with the correct structure and relationships.

### 2. Set Environment Variables
The app reads database credentials from environment variables — set these before running:

| Variable | Example Value |
|---|---|
| `DB_URL` | `jdbc:oracle:thin:@localhost:1521/XEPDB1` |
| `DB_USER` | your Oracle username |
| `DB_PASSWORD` | your Oracle password |

**In Eclipse:** Run → Run Configurations → Environment tab → add the three variables above.

### 3. Run the App
Run `Login.java` (contains the `main` method and is the application's entry point).

## Known Limitations

- No GUI responsiveness — Swing layout is fixed (`null` layout), not designed for resizing
- Login screen uses `PreparedStatement`, but a couple of signup forms still use string concatenation for queries (planned cleanup)
- Persistence is handled entirely through manual JDBC + SQL scripts — no migrations or ORM

## Author

Shruti Patil