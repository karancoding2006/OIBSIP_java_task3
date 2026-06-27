# Task 3 - ATM Interface

**Internship Program:** AICTE OASIS Infobyte Java Programming Internship  
**Task:** ATM Interface  
**Language:** Java  

---

## Objective

To build a console-based ATM Interface in Java using five classes following clean OOP design. The system authenticates a user with a User ID and PIN, and upon successful login, allows the user to perform banking operations including viewing transaction history, withdrawing, depositing, and transferring funds.

---

## Steps Performed

1. **Designed the class structure** — split responsibilities across five classes for clean OOP design.
2. **Implemented `Transaction.java`:**
   - Stores type, amount, and balance after each transaction.
   - Provides a formatted `toString()` for clean history display.
3. **Implemented `Account.java`:**
   - Manages balance and a list of transaction records.
   - Handles deposit, withdraw, and transfer with balance validation.
4. **Implemented `User.java`:**
   - Holds user credentials (ID and PIN).
   - Provides an `authenticate()` method to verify login details.
5. **Implemented `ATM.java`:**
   - Displays the main menu and handles all 5 operations.
   - Includes input validation for amounts and menu choices.
6. **Implemented `ATMMain.java`:**
   - Entry point with login flow and 3-attempt lockout security.
   - Launches the ATM session on successful login.
7. **Tested the program** for login validation, balance checks, transaction recording, and input handling.

---

## Tools Used

| Tool | Purpose |
|------|---------|
| Java (JDK) | Core programming language |
| `java.util.Scanner` | Reading console input from the user |
| `java.util.ArrayList` | Storing transaction history dynamically |
| VS Code / IntelliJ IDEA | Code editor / IDE |
| Terminal / Command Prompt | Compiling and running the program |

---

## Project Structure

```
ATMInterface/
│
├── Transaction.java   # Represents a single transaction record
├── Account.java       # Manages balance and transaction history
├── User.java          # Holds credentials and authentication logic
├── ATM.java           # Menu loop and all banking operations
└── ATMMain.java       # Entry point — login flow and session start
```

---

## How to Run

```bash
# Step 1: Compile all files
javac Transaction.java Account.java User.java ATM.java ATMMain.java

# Step 2: Run
java ATMMain
```

**Demo Credentials:**
- User ID: `user123`
- PIN: `1234`
- Starting Balance: `10000.00`

---

## Outcome

A fully functional console-based ATM Interface was successfully built in Java using five classes. The system authenticates users with a 3-attempt login lockout for security. Once logged in, users can view a formatted transaction history, withdraw or deposit funds with balance validation, and transfer money to another account. Every operation is recorded and reflected in the transaction history. The project demonstrates core Java concepts including OOP, class design, ArrayList, input validation, and control flow.

---

*Submitted as part of AICTE OASIS Infobyte Java Programming Internship — Task 3*
