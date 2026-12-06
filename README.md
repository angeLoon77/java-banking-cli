# Java Banking CLI

![Java](https://img.shields.io/badge/Java-25%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-2EA44F?style=flat-square)
![Architecture](https://img.shields.io/badge/Architecture-Three--Tier-0969DA?style=flat-square)

A modular, console-based banking engine built in pure Java. Structured around a three-tier architecture, the system enforces strict domain invariants for user authentication, automated account provisioning, precision ledger operations, and transaction auditing without external frameworks or third-party dependencies.

## System Architecture

The codebase enforces strict separation of concerns: the CLI presentation layer (`Main`) is completely decoupled from storage structures and communicates exclusively through service boundaries.

```mermaid
flowchart LR
    CLI[Main CLI] --> Auth[AuthService]
    CLI --> Pay[PaymentService]
    Auth --> UserRepo[(UserRepository)]
    Auth --> AccRepo[(AccountRepository)]
    Pay --> AccRepo
    Pay --> TxRepo[(TransactionRepository)]
```

### Project Layout

```text
src/
├── Main.java                   # CLI entrypoint, session state, and switch-based routing
├── AuthService.java            # Credential verification and atomic user/account provisioning
├── PaymentService.java         # Ledger mutations, balance queries, and statement retrieval
├── UserRepository.java         # In-memory user persistence
├── AccountRepository.java      # In-memory checking account and balance persistence
├── TransactionRepository.java  # Append-only in-memory transaction ledger
├── User.java                   # Immutable user credential record
├── Account.java                # Checking account domain model
└── Transactions.java           # Immutable transaction audit record
```

## Domain Rules & Invariants

| Domain Area | Enforced Rule |
| :--- | :--- |
| **Account Provisioning** | Registering a new user automatically generates and links a dedicated checking account with a unique identifier and a `0` initial balance. |
| **Identity Uniqueness** | Duplicate email registrations are rejected at the service layer before state mutation occurs. |
| **Ledger Validation** | Deposits and withdrawals reject zero or negative values (`amount <= 0`). |
| **Overdraft Protection** | Withdrawals exceeding the current account balance are blocked prior to mutating state or recording a transaction. |
| **Audit Trail** | Every approved `DEPOSIT` and `WITHDRAW` records an immutable snapshot containing account ID, operation type, amount, and timestamp. |

## Technical Highlights

- **Monetary Precision (`BigDecimal`):** Eliminates binary floating-point rounding errors by executing all arithmetic and threshold checks (`compareTo`) with `BigDecimal`.
- **Immutable Data Carriers (`record`):** Models `User` and `Transactions` as Java `record` types to prevent accidental state mutation across service and presentation boundaries.
- **Persistence-Ready Repository Layer:** Isolates state management behind repository classes, allowing in-memory collections to be swapped for a relational database (e.g., PostgreSQL via JDBC) without altering business rules.
- **Modern Java Syntax:** Leverages native `IO` console utilities (`IO.println`, `IO.readln`), instance `main` methods, arrow-syntax `switch` expressions, and `DateTimeFormatter` for presentation formatting.

## Sample Output

```text
# Authentication & Session Start
1 - Create Account | 2 - Login | 0 - Exit
2
Insert your Credentials!
Email: gabriel@example.com
Password: ********
Welcome to the Bank!

# Deposit Operation
1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout
1
Insert Amount: 1000
Your new balance is: 1000

# Withdrawal Operation
1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout
2
Insert the amount you'd like to withdraw: 300
Your new balance is: 700

# Formatted Account Statement
1 - Deposit | 2 - Withdraw | 3 - Balance | 4 - Statement | 0 - Logout
4
[06/12/2026 02:12:50] DEPOSIT  | $ 1000
[06/12/2026 02:12:54] WITHDRAW | $ 300
```