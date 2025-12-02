-- ========================================
-- My Bank - SQLite Database Schema
-- ========================================

-- This file contains the SQL schema for the My Bank application
-- These tables are automatically created by the application
-- This file is for reference only

-- ========================================
-- Table: accounts
-- Stores customer account information
-- ========================================

CREATE TABLE IF NOT EXISTS accounts (
    accountNumber INTEGER PRIMARY KEY,
    ownerName TEXT NOT NULL,
    balance REAL NOT NULL DEFAULT 0
);

-- Sample data (for testing):
-- INSERT INTO accounts (accountNumber, ownerName, balance) VALUES (1001, 'John Doe', 1000.00);
-- INSERT INTO accounts (accountNumber, ownerName, balance) VALUES (1002, 'Jane Smith', 500.00);

-- ========================================
-- Table: transactions
-- Records all financial transactions
-- ========================================

CREATE TABLE IF NOT EXISTS transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    accountNumber INTEGER NOT NULL,
    type TEXT NOT NULL,
    amount REAL NOT NULL,
    date TEXT NOT NULL
);

-- Sample data (for testing):
-- INSERT INTO transactions (accountNumber, type, amount, date) 
-- VALUES (1001, 'DEPOSIT', 1000.00, '2025-12-01 10:00:00');

-- ========================================
-- Useful Queries
-- ========================================

-- View all accounts
-- SELECT * FROM accounts;

-- View all transactions
-- SELECT * FROM transactions ORDER BY date DESC;

-- View transactions for a specific account
-- SELECT * FROM transactions WHERE accountNumber = 1001 ORDER BY date DESC;

-- Get account balance
-- SELECT accountNumber, ownerName, balance FROM accounts WHERE accountNumber = 1001;

-- Get total number of accounts
-- SELECT COUNT(*) as total_accounts FROM accounts;

-- Get total number of transactions
-- SELECT COUNT(*) as total_transactions FROM transactions;

-- Get total deposits
-- SELECT SUM(amount) as total_deposits FROM transactions WHERE type = 'DEPOSIT';

-- Get total withdrawals
-- SELECT SUM(amount) as total_withdrawals FROM transactions WHERE type = 'WITHDRAWAL';

-- Get account with highest balance
-- SELECT * FROM accounts ORDER BY balance DESC LIMIT 1;

-- Get recent transactions (last 10)
-- SELECT * FROM transactions ORDER BY id DESC LIMIT 10;

-- ========================================
-- Database Maintenance
-- ========================================

-- Backup database:
-- Copy the mybank.db file to a safe location

-- Reset database:
-- Delete mybank.db file and restart application

-- Clear all transactions:
-- DELETE FROM transactions;

-- Clear all accounts (also clears transactions):
-- DELETE FROM transactions;
-- DELETE FROM accounts;

-- ========================================
-- Notes
-- ========================================

-- 1. The database file is automatically created when you run the application
-- 2. Location: MyBank/database/mybank.db
-- 3. All tables are created automatically if they don't exist
-- 4. The application uses prepared statements for all queries
-- 5. Transfers are handled as transactions (ACID compliant)
