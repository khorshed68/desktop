# 💼 My Bank - Desktop Bank Account Management System

A complete, production-ready desktop banking application built with Java, JavaFX, and SQLite.

## 🎯 Features

- ✅ **Create Account** - Open new bank accounts with initial deposits
- 💰 **Deposit Money** - Add funds to any account securely
- 💳 **Withdraw Money** - Withdraw funds with balance validation
- 🔄 **Transfer Funds** - Transfer money between accounts instantly
- 💵 **Check Balance** - View account details and current balance
- 📊 **Transaction History** - Complete transaction tracking and filtering
- 🔒 **Secure Database** - SQLite with prepared statements
- 🎨 **Modern UI** - Beautiful JavaFX interface with professional CSS

## 📸 Screenshots

### Dashboard
Beautiful home screen with quick access to all features

### Transaction Management
Intuitive forms for deposits, withdrawals, and transfers

### Transaction History
Comprehensive view of all banking transactions

## 🛠️ Technology Stack

- **Language:** Java (JDK 17+)
- **UI Framework:** JavaFX
- **Database:** SQLite
- **Design:** FXML + CSS
- **Architecture:** MVC-inspired pattern

## 📋 Prerequisites

- Java JDK 17 or higher
- JavaFX SDK 17 or higher
- SQLite JDBC Driver
- Windows 10/11, macOS, or Linux

## 🚀 Quick Start

### 1. Install Java JDK 17+

Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/)

### 2. Download JavaFX SDK

Download from [Gluon](https://gluonhq.com/products/javafx/)

### 3. Download SQLite JDBC Driver

Download from [GitHub](https://github.com/xerial/sqlite-jdbc/releases)

### 4. Compile the Project

```powershell
javac --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "lib\sqlite-jdbc-3.45.0.0.jar" -d out src\com\mybank\*.java src\com\mybank\controllers\*.java src\com\mybank\database\*.java
```

### 5. Copy Resources

```powershell
Copy-Item -Path "resources\views\*" -Destination "out\resources\views\" -Recurse
Copy-Item -Path "resources\css\*" -Destination "out\resources\css\" -Recurse
```

### 6. Run the Application

```powershell
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\sqlite-jdbc-3.45.0.0.jar" com.mybank.Main
```

## 📁 Project Structure

```
MyBank/
├── src/
│   └── com/mybank/
│       ├── Main.java
│       ├── controllers/
│       │   ├── DashboardController.java
│       │   ├── CreateAccountController.java
│       │   ├── DepositController.java
│       │   ├── WithdrawController.java
│       │   ├── TransferController.java
│       │   ├── CheckBalanceController.java
│       │   └── TransactionHistoryController.java
│       └── database/
│           └── DatabaseHelper.java
├── resources/
│   ├── views/       # FXML files
│   └── css/         # Stylesheets
├── lib/             # SQLite JDBC driver
├── database/        # Auto-created database
└── documentation/   # Full documentation
```

## 💾 Database Schema

### accounts Table
| Column        | Type    | Description              |
|---------------|---------|--------------------------|
| accountNumber | INTEGER | Primary key              |
| ownerName     | TEXT    | Account holder name      |
| balance       | REAL    | Current balance          |

### transactions Table
| Column        | Type    | Description              |
|---------------|---------|--------------------------|
| id            | INTEGER | Auto-increment ID        |
| accountNumber | INTEGER | Related account          |
| type          | TEXT    | Transaction type         |
| amount        | REAL    | Transaction amount       |
| date          | TEXT    | Timestamp                |

## 🎨 UI Features

- **Modern Design** - Clean, professional interface
- **Gradient Buttons** - Beautiful hover effects
- **Smooth Animations** - Enhanced user experience
- **Responsive Layout** - Adapts to window size
- **Card-based Design** - Organized information display
- **Professional Color Scheme** - Blue and gray theme

## 🔒 Security Features

- ✅ Prepared statements (SQL injection prevention)
- ✅ Input validation on all forms
- ✅ Transaction atomicity for transfers
- ✅ Error handling and friendly messages

## 📚 Documentation

Comprehensive documentation available in the `documentation` folder:

- **Documentation.md** - Complete academic documentation
- **SETUP_GUIDE.md** - Detailed installation and setup instructions

## 🎓 Educational Purpose

This project is designed for:
- Learning Java programming
- Understanding JavaFX GUI development
- Database integration with SQLite
- Desktop application development
- Understanding banking system operations

## 🌟 Key Highlights

- **Beginner-Friendly** - Clean, simple code structure
- **No Complex OOP** - Straightforward procedural approach
- **Well-Documented** - Comments and documentation throughout
- **Production-Ready** - Professional quality and design
- **Complete Solution** - All features fully implemented

## 🔧 IDE Setup

### IntelliJ IDEA
1. Open project
2. Add JavaFX and SQLite libraries
3. Configure VM options: `--module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml`
4. Run Main.java

### Eclipse
1. Install e(fx)clipse plugin
2. Import project
3. Add libraries to build path
4. Set VM arguments in run configuration

### NetBeans
1. Open as Java project
2. Add JavaFX and SQLite JARs
3. Set VM options in project properties
4. Run

## 🧪 Testing

Sample test scenarios:

1. **Create Accounts**
   - Account 1001: John Doe, $1000
   - Account 1002: Jane Smith, $500

2. **Test Operations**
   - Deposit $200 to 1001
   - Withdraw $100 from 1001
   - Transfer $150 from 1001 to 1002
   - Check balances
   - View transaction history

## 📈 Future Enhancements

- User authentication system
- Multiple account types
- Interest calculation
- Report generation
- Export to PDF
- Email notifications
- Dark mode theme

## 👥 Author

My Bank Development Team

## 📄 License

Educational use - Free to use and modify

## 🤝 Contributing

This is an educational project. Feel free to fork and enhance!

## 📞 Support

For issues or questions, refer to the SETUP_GUIDE.md troubleshooting section.

---

**Version:** 1.0  
**Release Date:** December 1, 2025  

⭐ **Enjoy banking with My Bank!** ⭐
