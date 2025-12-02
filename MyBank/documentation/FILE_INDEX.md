# 📑 My Bank - Complete File Index

## Project File Organization

This document lists all files in the My Bank project with descriptions.

---

## 📂 Root Directory Files

| File | Description |
|------|-------------|
| README.md | Project overview and quick start guide |
| .gitignore | Git version control ignore rules |
| compile.bat | Windows batch compile script |
| compile.ps1 | PowerShell compile script |
| run.bat | Windows batch run script |
| run.ps1 | PowerShell run script |

---

## 📂 Source Code (`src/`)

### Main Package (`src/com/mybank/`)

| File | Lines | Description |
|------|-------|-------------|
| Main.java | ~60 | Application entry point, initializes database and launches UI |
| module-info.java | ~15 | Java module descriptor |

### Controllers Package (`src/com/mybank/controllers/`)

| File | Lines | Description |
|------|-------|-------------|
| DashboardController.java | ~70 | Main dashboard navigation controller |
| CreateAccountController.java | ~150 | Account creation logic and validation |
| DepositController.java | ~130 | Deposit transaction handler |
| WithdrawController.java | ~140 | Withdrawal transaction handler |
| TransferController.java | ~160 | Fund transfer between accounts |
| CheckBalanceController.java | ~120 | Balance inquiry display |
| TransactionHistoryController.java | ~180 | Transaction table and filtering |

**Total Controllers:** 7 files, ~950 lines

### Database Package (`src/com/mybank/database/`)

| File | Lines | Description |
|------|-------|-------------|
| DatabaseHelper.java | ~380 | All database operations with prepared statements |

---

## 📂 Resources (`resources/`)

### FXML Views (`resources/views/`)

| File | Lines | Description |
|------|-------|-------------|
| Dashboard.fxml | ~90 | Main dashboard with feature cards |
| CreateAccount.fxml | ~65 | Account creation form |
| Deposit.fxml | ~55 | Deposit form |
| Withdraw.fxml | ~55 | Withdrawal form |
| Transfer.fxml | ~65 | Transfer form |
| CheckBalance.fxml | ~75 | Balance display with card |
| TransactionHistory.fxml | ~60 | Transaction table view |

**Total FXML:** 7 files, ~465 lines

### Stylesheets (`resources/css/`)

| File | Lines | Description |
|------|-------|-------------|
| style.css | ~280 | Complete professional theme with gradients, animations, shadows |

---

## 📂 Documentation (`documentation/`)

| File | Lines | Description |
|------|-------|-------------|
| Documentation.md | ~650 | Complete academic documentation |
| SETUP_GUIDE.md | ~450 | Step-by-step installation guide |
| QUICK_REFERENCE.md | ~350 | Quick reference and commands |
| PROJECT_SUMMARY.md | ~550 | Comprehensive project summary |
| DEPENDENCIES.md | ~350 | Dependency download guide |
| database_schema.sql | ~120 | SQL schema and example queries |
| FILE_INDEX.md | ~200 | This file |

**Total Documentation:** 7 files, ~2,670 lines

---

## 📂 Library (`lib/`)

| File | Size | Description |
|------|------|-------------|
| sqlite-jdbc-3.45.0.0.jar | ~8 MB | SQLite JDBC driver (user-provided) |

**Note:** User must download and place this file

---

## 📂 Database (`database/`)

| File | Description |
|------|-------------|
| mybank.db | Auto-created SQLite database file |

**Note:** Created automatically on first run

---

## 📊 Project Statistics

### Code Files
| Type | Count | Total Lines |
|------|-------|-------------|
| Java Source | 9 | ~1,550 |
| FXML Views | 7 | ~465 |
| CSS | 1 | ~280 |
| **Subtotal** | **17** | **~2,295** |

### Documentation Files
| Type | Count | Total Lines |
|------|-------|-------------|
| Markdown | 6 | ~2,470 |
| SQL | 1 | ~120 |
| **Subtotal** | **7** | **~2,590** |

### Script Files
| Type | Count | Lines |
|------|-------|-------|
| Batch | 2 | ~80 |
| PowerShell | 2 | ~100 |
| **Subtotal** | **4** | **~180** |

### **Grand Total**
- **Files:** 29
- **Lines of Code/Docs:** ~5,065
- **Size:** ~2,000+ lines of functional code

---

## 🗂️ Directory Structure

```
MyBank/
│
├── 📄 README.md
├── 📄 .gitignore
├── 📄 compile.bat
├── 📄 compile.ps1
├── 📄 run.bat
├── 📄 run.ps1
│
├── 📁 src/
│   ├── 📄 module-info.java
│   └── 📁 com/
│       └── 📁 mybank/
│           ├── 📄 Main.java
│           ├── 📁 controllers/
│           │   ├── 📄 DashboardController.java
│           │   ├── 📄 CreateAccountController.java
│           │   ├── 📄 DepositController.java
│           │   ├── 📄 WithdrawController.java
│           │   ├── 📄 TransferController.java
│           │   ├── 📄 CheckBalanceController.java
│           │   └── 📄 TransactionHistoryController.java
│           └── 📁 database/
│               └── 📄 DatabaseHelper.java
│
├── 📁 resources/
│   ├── 📁 views/
│   │   ├── 📄 Dashboard.fxml
│   │   ├── 📄 CreateAccount.fxml
│   │   ├── 📄 Deposit.fxml
│   │   ├── 📄 Withdraw.fxml
│   │   ├── 📄 Transfer.fxml
│   │   ├── 📄 CheckBalance.fxml
│   │   └── 📄 TransactionHistory.fxml
│   └── 📁 css/
│       └── 📄 style.css
│
├── 📁 lib/
│   └── 📦 sqlite-jdbc-3.45.0.0.jar (user-provided)
│
├── 📁 database/
│   └── 💾 mybank.db (auto-created)
│
├── 📁 documentation/
│   ├── 📄 Documentation.md
│   ├── 📄 SETUP_GUIDE.md
│   ├── 📄 QUICK_REFERENCE.md
│   ├── 📄 PROJECT_SUMMARY.md
│   ├── 📄 DEPENDENCIES.md
│   ├── 📄 database_schema.sql
│   └── 📄 FILE_INDEX.md
│
└── 📁 out/ (created after compilation)
    ├── 📁 com/mybank/...
    └── 📁 resources/...
```

---

## 📝 File Categories

### Essential Runtime Files
- Main.java
- All Controllers (7 files)
- DatabaseHelper.java
- All FXML files (7 files)
- style.css
- sqlite-jdbc JAR

### Build & Run Scripts
- compile.bat / compile.ps1
- run.bat / run.ps1

### Documentation & Guides
- README.md
- Documentation.md
- SETUP_GUIDE.md
- QUICK_REFERENCE.md
- PROJECT_SUMMARY.md
- DEPENDENCIES.md

### Development Files
- module-info.java
- .gitignore
- database_schema.sql
- FILE_INDEX.md

---

## 🔍 Key File Purposes

### Main.java
Entry point that:
- Initializes database
- Loads Dashboard.fxml
- Sets up primary stage
- Handles application lifecycle

### DatabaseHelper.java
Central database class providing:
- Database connection management
- Table creation
- Account operations (CRUD)
- Transaction management
- Prepared statement execution

### Controllers
Each controller manages one screen:
- Event handling
- Input validation
- Database interaction
- Navigation between screens
- Status message display

### FXML Files
Define UI layout for:
- Sidebar navigation
- Form inputs
- Buttons and labels
- Table views
- Visual containers

### style.css
Provides styling for:
- Color scheme
- Gradients
- Shadows and effects
- Button styles
- Form layouts
- Table appearance
- Animations

---

## 📦 Generated Files

After compilation, these are created:

### Output Directory (`out/`)
```
out/
├── com/
│   └── mybank/
│       ├── Main.class
│       ├── controllers/
│       │   └── (7 .class files)
│       └── database/
│           └── DatabaseHelper.class
└── resources/
    ├── views/
    │   └── (7 .fxml files - copied)
    └── css/
        └── style.css (copied)
```

### Database Directory (`database/`)
```
database/
├── mybank.db (created on first run)
└── mybank.db-journal (temporary, during transactions)
```

---

## 📋 File Checklist

Before running the application, verify these files exist:

### Required for Compilation
- [ ] All 9 Java source files
- [ ] module-info.java
- [ ] All 7 FXML files
- [ ] style.css
- [ ] sqlite-jdbc JAR in lib/

### Required for Execution
- [ ] All compiled .class files in out/
- [ ] Resources copied to out/resources/
- [ ] sqlite-jdbc JAR accessible
- [ ] database/ folder exists (for DB creation)

### Optional but Recommended
- [ ] All documentation files
- [ ] Build scripts
- [ ] README.md
- [ ] .gitignore

---

## 🎯 File Navigation Guide

**Want to understand the code flow?**
1. Start with `Main.java`
2. Look at `Dashboard.fxml` and `DashboardController.java`
3. Explore other controllers for specific features
4. Review `DatabaseHelper.java` for database logic

**Need to modify the UI?**
1. Edit FXML files in `resources/views/`
2. Adjust styling in `resources/css/style.css`
3. Update controllers if adding new UI elements

**Want to add features?**
1. Create new FXML in `resources/views/`
2. Create new controller in `src/com/mybank/controllers/`
3. Add database methods in `DatabaseHelper.java`
4. Update navigation in existing controllers

**Need help setting up?**
1. Read `SETUP_GUIDE.md` first
2. Check `DEPENDENCIES.md` for downloads
3. Use `QUICK_REFERENCE.md` for commands
4. Review `Documentation.md` for details

---

## 📈 File Complexity Levels

| File | Complexity | Lines |
|------|-----------|-------|
| Main.java | ⭐ Simple | ~60 |
| DashboardController.java | ⭐ Simple | ~70 |
| CreateAccountController.java | ⭐⭐ Medium | ~150 |
| DepositController.java | ⭐⭐ Medium | ~130 |
| WithdrawController.java | ⭐⭐ Medium | ~140 |
| TransferController.java | ⭐⭐⭐ Complex | ~160 |
| CheckBalanceController.java | ⭐⭐ Medium | ~120 |
| TransactionHistoryController.java | ⭐⭐⭐ Complex | ~180 |
| DatabaseHelper.java | ⭐⭐⭐ Complex | ~380 |

---

## ✅ All Files Accounted For

**Total Project Files:** 29 (+ generated files)
**Documentation Status:** ✅ Complete
**Code Status:** ✅ Complete
**Build Scripts:** ✅ Complete

---

**Last Updated:** December 1, 2025  
**Index Version:** 1.0
