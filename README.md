# Expense Sharing Application – Backend Design

## Overview

This project is a simplified backend design of an expense sharing application
similar to Splitwise. The objective is to demonstrate backend system design,
clean code structure, data modeling, and balance calculation logic.

The solution focuses on **how expenses are split, how balances are tracked,
and how dues are simplified**, rather than UI or database concerns.

---

## Features Implemented

- Create users and groups
- Add shared expenses within a group
- Supported split types:
  - Equal split
  - Exact amount split
  - Percentage split
- Track balances (who owes whom)
- Simplify balances to minimize transactions
- Settle dues between users

---

## Technology Stack

- **Language:** Java
- **Concepts Used:** OOP, Collections, Strategy Pattern
- **Storage:** In-memory data structures (`HashMap`, `List`)
- **Frameworks:** None (as per assignment scope)

---

## Project Structure

expense-sharing-app/
│
├── model/
│ ├── User.java
│ ├── Group.java
│ └── Expense.java
│
├── service/
│ ├── ExpenseService.java
│ ├── BalanceService.java
│ └── GroupService.java
│
├── strategy/
│ ├── SplitStrategy.java
│ ├── EqualSplitStrategy.java
│ ├── ExactSplitStrategy.java
│ └── PercentageSplitStrategy.java
│
├── util/
│ ├── SplitType.java
│ └── ValidationUtil.java
│
├── Main.java
└── README.md

yaml
Copy code

---

## Design Decisions

### 1. Strategy Pattern for Expense Splits

Each split type (Equal, Exact, Percentage) is implemented using a separate
strategy class. This avoids conditional logic and makes the system clean,
extensible, and easy to maintain.

### 2. Balance Tracking Approach

Balances are stored using a nested map structure:

balances[A][B] = amount

yaml
Copy code

This means:

> User **B owes User A** the specified amount.

This structure allows efficient balance updates and simplifies the process
of calculating net dues.

### 3. Balance Simplification Logic

- A net balance is calculated for each user
- Positive balance indicates the user should receive money
- Negative balance indicates the user owes money
- Intermediate debts are eliminated to minimize transactions

This approach mirrors how real-world expense sharing systems like Splitwise
simplify balances internally.

### 4. Input Validation

Validation is handled using a utility class to ensure:

- Exact split amounts equal the total expense
- Percentage splits sum to 100%
- Negative values are not allowed

This prevents inconsistent financial data from entering the system.

---

## Assumptions

- Users are uniquely identified
- No authentication or authorization is required
- No database or persistent storage is used
- All data is stored in memory
- Single-currency system
- Precision handling is simplified for clarity

---

## How to Run

1. Compile all Java files
2. Run `Main.java`
3. Observe console output demonstrating:
   - Expense addition
   - Balance tracking
   - Balance simplification

---

## Sample Output (Illustrative)

=== Adding Equal Split Expense ===
Bob owes Alice : ₹200.00
Charlie owes Alice : ₹200.00

=== Adding Exact Split Expense ===
Alice owes Bob : ₹300.00
Charlie owes Bob : ₹100.00

=== Adding Percentage Split Expense ===
Alice owes Charlie : ₹500.00
Bob owes Charlie : ₹300.00

=== Simplified Balances ===
Alice owes Charlie : ₹400.00
Bob owes Charlie : ₹100.00

yaml
Copy code

---

## Conclusion

This project demonstrates a clean and well-structured backend design with
clear separation of concerns, appropriate use of design patterns, and correct
financial logic. The focus is on correctness, maintainability, and clarity,
in line with real-world backend engineering practices.
