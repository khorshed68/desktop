# 📋 My Bank - Quick Reference Guide

## Essential Commands

### Compile the Project
```powershell
# Windows Batch
compile.bat

# PowerShell
.\compile.ps1

# Manual
javac --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "lib\sqlite-jdbc-3.45.0.0.jar" -d out src\com\mybank\*.java src\com\mybank\controllers\*.java src\com\mybank\database\*.java
```

### Run the Application
```powershell
# Windows Batch
run.bat

# PowerShell
.\run.ps1

# Manual
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\sqlite-jdbc-3.45.0.0.jar" com.mybank.Main
```

---

## File Locations

| Item | Path |
|------|------|
| Main Application | `src/com/mybank/Main.java` |
| Controllers | `src/com/mybank/controllers/` |
| Database Helper | `src/com/mybank/database/DatabaseHelper.java` |
| FXML Views | `resources/views/` |
| CSS Styles | `resources/css/style.css` |
| Database File | `database/mybank.db` (auto-created) |
| Documentation | `documentation/` |

---

## Important Paths to Update

When setting up on your system, update these paths in:

### compile.bat and run.bat
```batch
set JAVAFX_PATH=C:\javafx-sdk-17\lib
set SQLITE_JAR=lib\sqlite-jdbc-3.45.0.0.jar
```

### compile.ps1 and run.ps1
```powershell
$JAVAFX_PATH = "C:\javafx-sdk-17\lib"
$SQLITE_JAR = "lib\sqlite-jdbc-3.45.0.0.jar"
```

---

## VM Options for IDEs

Use these VM options when configuring run configurations:

```
--module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml
```

**Remember to update the path to match your JavaFX installation!**

---

## Common Operations

### Create Account
- Navigate to "Create Account"
- Enter account number (e.g., 1001)
- Enter owner name
- Enter initial deposit
- Click "Create Account"

### Deposit Money
- Navigate to "Deposit Money"
- Enter account number
- Enter amount
- Click "Deposit"

### Withdraw Money
- Navigate to "Withdraw Money"
- Enter account number
- Enter amount (must have sufficient balance)
- Click "Withdraw"

### Transfer Funds
- Navigate to "Transfer Funds"
- Enter sender account number
- Enter receiver account number
- Enter amount
- Click "Transfer"

### Check Balance
- Navigate to "Check Balance"
- Enter account number
- Click "Check Balance"

### View Transaction History
- Navigate to "Transaction History"
- Optionally filter by account number
- Click "Show Transactions" or "Show All"

---

## Database Information

### Location
`database/mybank.db`

### Tables

**accounts**
- accountNumber (INTEGER, PRIMARY KEY)
- ownerName (TEXT)
- balance (REAL)

**transactions**
- id (INTEGER, AUTO INCREMENT)
- accountNumber (INTEGER)
- type (TEXT)
- amount (REAL)
- date (TEXT)

### Access Database Directly

Use SQLite tools like:
- SQLite Browser (https://sqlitebrowser.org/)
- Command line: `sqlite3 database/mybank.db`

---

## Troubleshooting Quick Fixes

### "javac is not recognized"
```powershell
# Check Java installation
java -version

# Set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:Path += ";$env:JAVA_HOME\bin"
```

### "JavaFX runtime components are missing"
- Verify JavaFX path in VM options
- Ensure JavaFX SDK is downloaded
- Check `--module-path` is correct

### "ClassNotFoundException: org.sqlite.JDBC"
- Verify `sqlite-jdbc-X.X.X.X.jar` is in `lib` folder
- Check `-cp` includes the JAR file

### "Cannot find FXML files"
- Ensure resources are copied to `out/resources/`
- Run compile script again

### Database errors
- Check `database` folder exists
- Verify write permissions
- Delete `mybank.db` to reset

---

## Testing Checklist

- [ ] Create account with initial deposit > 0
- [ ] Create account with initial deposit = 0
- [ ] Deposit money to existing account
- [ ] Try to deposit to non-existent account (should fail)
- [ ] Withdraw money with sufficient balance
- [ ] Try to withdraw more than balance (should fail)
- [ ] Transfer between two existing accounts
- [ ] Try to transfer to same account (should fail)
- [ ] Check balance of existing account
- [ ] View transaction history for specific account
- [ ] View all transactions

---

## System Requirements

**Minimum:**
- Windows 10/11
- Java JDK 17+
- 2 GB RAM
- 100 MB disk space

**Recommended:**
- 4 GB RAM
- 1920x1080 display

---

## Project Statistics

| Metric | Count |
|--------|-------|
| Java Classes | 9 |
| FXML Files | 7 |
| CSS Files | 1 |
| Database Tables | 2 |
| Features | 7 |
| Lines of Code | ~1500+ |

---

## Default Test Data

Use these for testing:

**Account 1:**
- Account Number: 1001
- Owner: John Doe
- Initial Deposit: 1000.00

**Account 2:**
- Account Number: 1002
- Owner: Jane Smith
- Initial Deposit: 500.00

---

## Keyboard Shortcuts (in IDE)

**IntelliJ IDEA:**
- Run: Shift + F10
- Stop: Ctrl + F2
- Build: Ctrl + F9

**Eclipse:**
- Run: Ctrl + F11
- Stop: Ctrl + F2
- Build: Ctrl + B

**NetBeans:**
- Run: F6
- Stop: Shift + F5
- Build: F11

---

## Quick Links

- [JavaFX Documentation](https://openjfx.io/)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [Java Documentation](https://docs.oracle.com/en/java/)

---

## Version Information

- **Application Version:** 1.0
- **Java Version Required:** 17+
- **JavaFX Version Required:** 17+
- **SQLite JDBC Version:** 3.45.0.0+

---

**Last Updated:** December 1, 2025
