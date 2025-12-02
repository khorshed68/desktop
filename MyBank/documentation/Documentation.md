# 💼 My Bank - Desktop Bank Account Management System

## Academic Documentation

---

## TABLE OF CONTENTS

1. Abstract
2. Introduction
3. Objectives
4. System Overview
5. Feature Description
6. Database Details
7. User Interface Explanation
8. Advantages of the System
9. Conclusion
10. Future Improvements

---

## 1. ABSTRACT

The **My Bank Desktop Application** is a comprehensive banking management system developed using Java, JavaFX, and SQLite. This application provides a complete solution for managing bank accounts, performing transactions, and maintaining financial records in a secure and user-friendly environment. The system implements core banking functionalities including account creation, deposits, withdrawals, fund transfers, balance inquiries, and transaction history tracking.

Built with modern UI/UX principles, the application features an intuitive graphical interface designed with FXML and styled with professional CSS. The backend utilizes SQLite database with prepared statements to ensure data integrity and security. This project demonstrates practical implementation of desktop application development, database management, and user interface design, making it suitable for academic learning and understanding fundamental banking system operations.

**Keywords:** Bank Management System, JavaFX, SQLite, Desktop Application, Financial Management

---

## 2. INTRODUCTION

### 2.1 Background

In the digital age, banking operations have become increasingly automated and computerized. Traditional manual banking systems are being replaced by sophisticated software solutions that offer speed, accuracy, and convenience. A desktop banking application serves as a fundamental tool for understanding how modern banking systems operate at a technical level.

### 2.2 Purpose

The purpose of developing **My Bank** is to create a functional, beginner-friendly desktop application that simulates real-world banking operations. This system is designed to:

- Provide hands-on learning experience in Java programming
- Demonstrate practical application of JavaFX for GUI development
- Showcase database integration using SQLite
- Implement secure transaction processing
- Create an aesthetically pleasing and professional user interface

### 2.3 Scope

This banking system covers the essential operations required for basic account management:

- Creating new customer accounts
- Depositing money into accounts
- Withdrawing money from accounts
- Transferring funds between accounts
- Checking account balances
- Viewing comprehensive transaction histories

The system is designed for educational purposes and demonstrates fundamental concepts in software development, database management, and user interface design.

---

## 3. OBJECTIVES

### 3.1 Primary Objectives

1. **Develop a Fully Functional Banking Application**
   - Implement all core banking operations
   - Ensure data persistence using SQLite database
   - Create a responsive and intuitive user interface

2. **Ensure Data Security and Integrity**
   - Use prepared statements to prevent SQL injection
   - Implement proper validation for all user inputs
   - Maintain ACID properties for financial transactions

3. **Create a Professional User Experience**
   - Design modern and attractive UI with JavaFX
   - Implement smooth navigation between screens
   - Provide clear feedback for all user actions

### 3.2 Educational Objectives

1. Demonstrate practical implementation of Java programming concepts
2. Showcase JavaFX capabilities for desktop application development
3. Illustrate database design and SQL operations
4. Present clean, readable, and well-documented code
5. Provide a foundation for understanding banking system architecture

---

## 4. SYSTEM OVERVIEW

### 4.1 Technology Stack

**Programming Language:**
- Java (JDK 17 or higher)

**User Interface:**
- JavaFX Framework
- FXML for view layouts
- CSS for styling and themes

**Database:**
- SQLite (embedded database)
- JDBC for database connectivity

**Development Approach:**
- Procedural programming (simplified for beginners)
- Event-driven architecture
- MVC-inspired structure (Models, Views, Controllers)

### 4.2 System Architecture

The application follows a three-tier architecture:

1. **Presentation Layer (UI)**
   - FXML files defining the layout
   - CSS stylesheets for visual design
   - JavaFX components for user interaction

2. **Business Logic Layer (Controllers)**
   - Event handlers for user actions
   - Input validation
   - Data processing and formatting

3. **Data Access Layer (Database)**
   - DatabaseHelper class for all database operations
   - Prepared statements for secure queries
   - SQLite database for data persistence

### 4.3 Project Structure

```
MyBank/
├── src/
│   └── com/
│       └── mybank/
│           ├── Main.java
│           ├── controllers/
│           │   ├── DashboardController.java
│           │   ├── CreateAccountController.java
│           │   ├── DepositController.java
│           │   ├── WithdrawController.java
│           │   ├── TransferController.java
│           │   ├── CheckBalanceController.java
│           │   └── TransactionHistoryController.java
│           └── database/
│               └── DatabaseHelper.java
├── resources/
│   ├── views/
│   │   ├── Dashboard.fxml
│   │   ├── CreateAccount.fxml
│   │   ├── Deposit.fxml
│   │   ├── Withdraw.fxml
│   │   ├── Transfer.fxml
│   │   ├── CheckBalance.fxml
│   │   └── TransactionHistory.fxml
│   └── css/
│       └── style.css
├── database/
│   └── mybank.db (created automatically)
└── documentation/
    └── Documentation.md
```

---

## 5. FEATURE DESCRIPTION

### 5.1 Create Account

**Purpose:** Register new customers and create bank accounts

**Inputs:**
- Account Number (unique integer identifier)
- Owner Name (account holder's full name)
- Initial Deposit (starting balance, can be zero)

**Process:**
1. Validate all input fields
2. Check if account number already exists
3. Insert new account record into database
4. Record initial deposit as first transaction (if amount > 0)
5. Display success or error message

**Validations:**
- Account number must be positive
- Owner name cannot be empty
- Initial deposit cannot be negative
- Duplicate account numbers are rejected

### 5.2 Deposit Money

**Purpose:** Add funds to an existing account

**Inputs:**
- Account Number
- Deposit Amount

**Process:**
1. Validate inputs
2. Verify account exists
3. Update account balance
4. Record deposit transaction with timestamp
5. Display new balance

**Validations:**
- Account must exist
- Amount must be positive
- Numeric format validation

### 5.3 Withdraw Money

**Purpose:** Deduct funds from an account

**Inputs:**
- Account Number
- Withdrawal Amount

**Process:**
1. Validate inputs
2. Verify account exists
3. Check sufficient balance
4. Deduct amount from balance
5. Record withdrawal transaction
6. Display updated balance

**Validations:**
- Account must exist
- Amount must be positive
- Sufficient balance required
- Cannot withdraw more than available balance

### 5.4 Transfer Funds

**Purpose:** Move money between two accounts

**Inputs:**
- From Account Number (sender)
- To Account Number (receiver)
- Transfer Amount

**Process:**
1. Validate all inputs
2. Verify both accounts exist
3. Check sender has sufficient balance
4. Deduct from sender account
5. Add to receiver account
6. Record two separate transaction logs
7. Use database transaction for atomicity

**Validations:**
- Both accounts must exist
- Cannot transfer to same account
- Sender must have sufficient balance
- Amount must be positive

### 5.5 Check Balance

**Purpose:** View current account balance and details

**Inputs:**
- Account Number

**Process:**
1. Validate account number
2. Verify account exists
3. Retrieve account details
4. Display information in formatted card

**Output:**
- Account Number
- Owner Name
- Current Balance

### 5.6 Transaction History

**Purpose:** View all transactions with filtering capability

**Inputs:**
- Account Number (optional filter)

**Process:**
1. Load all transactions or filtered by account
2. Display in sortable table format
3. Show transaction details

**Display Columns:**
- Transaction ID
- Account Number
- Transaction Type
- Amount
- Date and Time

**Features:**
- Filter by specific account
- View all transactions
- Sortable columns
- Formatted currency display

---

## 6. DATABASE DETAILS

### 6.1 Database Design

**Database Management System:** SQLite 3
**Database File:** mybank.db (created in database/ folder)

### 6.2 Database Schema

#### Table 1: accounts

Stores customer account information

| Column Name    | Data Type | Constraints           | Description                |
|----------------|-----------|------------------------|----------------------------|
| accountNumber  | INTEGER   | PRIMARY KEY            | Unique account identifier  |
| ownerName      | TEXT      | NOT NULL               | Account holder's name      |
| balance        | REAL      | NOT NULL, DEFAULT 0    | Current account balance    |

**SQL Definition:**
```sql
CREATE TABLE IF NOT EXISTS accounts (
    accountNumber INTEGER PRIMARY KEY,
    ownerName TEXT NOT NULL,
    balance REAL NOT NULL DEFAULT 0
);
```

#### Table 2: transactions

Records all financial transactions

| Column Name    | Data Type | Constraints                      | Description                    |
|----------------|-----------|-----------------------------------|--------------------------------|
| id             | INTEGER   | PRIMARY KEY AUTOINCREMENT         | Transaction ID                 |
| accountNumber  | INTEGER   | NOT NULL                          | Related account                |
| type           | TEXT      | NOT NULL                          | Transaction type               |
| amount         | REAL      | NOT NULL                          | Transaction amount             |
| date           | TEXT      | NOT NULL                          | Transaction timestamp          |

**SQL Definition:**
```sql
CREATE TABLE IF NOT EXISTS transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    accountNumber INTEGER NOT NULL,
    type TEXT NOT NULL,
    amount REAL NOT NULL,
    date TEXT NOT NULL
);
```

### 6.3 Transaction Types

- **DEPOSIT** - Money added to account
- **WITHDRAWAL** - Money deducted from account
- **TRANSFER OUT to [account]** - Money sent to another account
- **TRANSFER IN from [account]** - Money received from another account

### 6.4 Security Measures

1. **Prepared Statements:** All database queries use prepared statements to prevent SQL injection attacks
2. **Input Validation:** All user inputs are validated before database operations
3. **Transaction Management:** Fund transfers use database transactions to ensure atomicity
4. **Data Integrity:** Primary key and NOT NULL constraints ensure data consistency

### 6.5 Database Operations

All database operations are handled by the `DatabaseHelper` class:

- `initializeDatabase()` - Create database and tables
- `createAccount()` - Insert new account
- `deposit()` - Add funds
- `withdraw()` - Deduct funds
- `transfer()` - Move funds between accounts
- `getBalance()` - Retrieve account balance
- `getOwnerName()` - Get account holder name
- `getTransactions()` - Retrieve transaction history
- `accountExists()` - Verify account existence

---

## 7. USER INTERFACE EXPLANATION

### 7.1 Design Philosophy

The user interface is designed with the following principles:

1. **Simplicity:** Clean, uncluttered layouts
2. **Consistency:** Uniform design across all screens
3. **Intuitiveness:** Self-explanatory navigation
4. **Visual Appeal:** Modern gradients, shadows, and animations
5. **Accessibility:** Clear labels and error messages

### 7.2 Layout Structure

Each screen follows a consistent two-panel layout:

**Left Panel (Sidebar):**
- Application branding
- Navigation menu with icons
- Active page indicator
- Footer information

**Right Panel (Main Content):**
- Page title and description
- Form inputs or data displays
- Action buttons
- Status messages

### 7.3 Screen Descriptions

#### Dashboard
- Welcome message
- Four feature cards with quick access
- Visual overview of main functionalities

#### Create Account
- Three input fields (Account Number, Owner Name, Initial Deposit)
- Create and Clear buttons
- Success/error status display

#### Deposit Money
- Account number input
- Amount input
- Deposit and Clear buttons
- Transaction confirmation

#### Withdraw Money
- Similar to Deposit screen
- Additional balance validation feedback

#### Transfer Funds
- From and To account inputs
- Transfer amount input
- Validation for both accounts
- Transfer confirmation

#### Check Balance
- Account number input
- Attractive balance display card
- Shows account details and current balance

#### Transaction History
- Filter options
- Sortable data table
- All transaction records
- Account-specific filtering

### 7.4 CSS Styling Features

**Color Scheme:**
- Primary: Blue gradient (#3498db to #2980b9)
- Sidebar: Dark gray gradient (#2c3e50 to #34495e)
- Background: Light gray (#f5f6fa)
- Success: Green (#27ae60)
- Error: Red (#e74c3c)

**Visual Effects:**
- Drop shadows for depth
- Gradient backgrounds
- Hover effects on buttons
- Smooth transitions
- Rounded corners
- Professional card layouts

---

## 8. ADVANTAGES OF THE SYSTEM

### 8.1 User Benefits

1. **Easy to Use**
   - Intuitive interface requires no training
   - Clear navigation and visual feedback
   - Self-explanatory forms and buttons

2. **Fast and Efficient**
   - Quick transaction processing
   - Instant balance updates
   - Real-time validation

3. **Reliable**
   - Data persistence using SQLite
   - Transaction integrity
   - Error handling and validation

4. **Comprehensive**
   - All essential banking operations
   - Complete transaction tracking
   - Detailed account information

### 8.2 Technical Benefits

1. **Secure**
   - Prepared statements prevent SQL injection
   - Input validation prevents errors
   - Database transactions ensure atomicity

2. **Maintainable**
   - Clean, well-commented code
   - Separation of concerns (MVC pattern)
   - Modular design

3. **Scalable**
   - Easy to add new features
   - Database can grow without performance issues
   - Flexible architecture

4. **Cross-Platform**
   - Runs on Windows, Mac, and Linux
   - JavaFX provides consistent UI
   - SQLite is platform-independent

### 8.3 Educational Benefits

1. **Learning Tool**
   - Demonstrates real-world application development
   - Practical database integration
   - UI/UX design principles

2. **Beginner-Friendly**
   - Simple procedural approach
   - Well-documented code
   - Clear project structure

3. **Foundation for Advanced Topics**
   - Can be extended with OOP concepts
   - Base for learning authentication
   - Introduction to financial systems

---

## 9. CONCLUSION

The **My Bank Desktop Application** successfully demonstrates the development of a complete banking management system using modern Java technologies. The project achieves its primary objectives by implementing all core banking functionalities with a professional, user-friendly interface and secure database backend.

Key achievements include:

1. **Complete Functionality:** All seven major features are fully implemented and tested
2. **Professional Design:** Modern UI with attractive styling and smooth user experience
3. **Data Security:** Prepared statements and validation ensure secure operations
4. **Clean Code:** Well-structured, documented, and beginner-friendly implementation
5. **Educational Value:** Serves as an excellent learning resource for students

The application demonstrates that desktop banking systems can be built with relatively simple technologies while maintaining professional standards. The use of JavaFX for the interface and SQLite for data storage provides a robust foundation that is easy to understand and extend.

This project serves as an excellent starting point for understanding:
- Desktop application development
- Database design and integration
- User interface programming
- Transaction management
- Financial software systems

---

## 10. FUTURE IMPROVEMENTS

### 10.1 Feature Enhancements

1. **User Authentication**
   - Login system with username and password
   - Role-based access (admin, customer)
   - Session management

2. **Advanced Account Features**
   - Multiple account types (savings, checking)
   - Interest calculation
   - Account statements generation
   - Mini statements

3. **Enhanced Reporting**
   - Monthly/yearly reports
   - Graphical charts and statistics
   - Export to PDF or Excel
   - Balance history graphs

4. **Additional Banking Operations**
   - Loan management
   - Fixed deposits
   - Recurring deposits
   - Bill payments

### 10.2 Technical Improvements

1. **Security Enhancements**
   - Password encryption
   - Transaction limits
   - Audit logging
   - Backup and recovery

2. **Performance Optimization**
   - Database indexing
   - Query optimization
   - Caching mechanisms
   - Lazy loading for large datasets

3. **Architecture Improvements**
   - Full OOP implementation
   - Design patterns (Factory, Singleton)
   - Dependency injection
   - Unit testing

4. **UI/UX Enhancements**
   - Dark mode theme
   - Customizable themes
   - Animations and transitions
   - Keyboard shortcuts
   - Multi-language support

### 10.3 Integration Possibilities

1. **Network Features**
   - Client-server architecture
   - Multi-user support
   - Cloud database integration
   - Real-time synchronization

2. **External Services**
   - Email notifications
   - SMS alerts
   - API integration
   - Payment gateway integration

3. **Mobile Extension**
   - Android/iOS companion app
   - Responsive web version
   - Cross-platform synchronization

### 10.4 Compliance and Standards

1. **Banking Standards**
   - Implement banking regulations
   - Compliance with financial standards
   - Audit trail requirements

2. **Data Protection**
   - GDPR compliance
   - Data encryption
   - Privacy controls

---

## APPENDIX

### A. System Requirements

**Minimum Requirements:**
- Operating System: Windows 10/11, macOS 10.14+, Linux (Ubuntu 18.04+)
- Java: JDK 17 or higher
- RAM: 2 GB
- Disk Space: 100 MB
- Display: 1024x768 resolution

**Recommended Requirements:**
- RAM: 4 GB or more
- Display: 1920x1080 resolution

### B. Dependencies

- JavaFX SDK 17 or higher
- SQLite JDBC Driver (sqlite-jdbc-3.x.x.jar)

### C. License

This project is developed for educational purposes.

### D. References

1. Oracle JavaFX Documentation
2. SQLite Official Documentation
3. Java SE Development Kit Documentation
4. JavaFX CSS Reference Guide

---

**Document Version:** 1.0  
**Last Updated:** December 1, 2025  
**Author:** My Bank Development Team
