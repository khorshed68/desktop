package com.mybank.database;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Database Helper for SQLite Operations
 * Handles all database interactions with prepared statements
 */
public class DatabaseHelper {
    
    private static final String DB_URL = "jdbc:sqlite:database/mybank.db";
    private static Connection connection = null;
    
    /**
     * Initialize database connection and create tables if not exist
     */
    public static void initializeDatabase() {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            
            // Establish connection
            connection = DriverManager.getConnection(DB_URL);
            
            // Create tables
            createTables();
            
            System.out.println("Database initialized successfully!");
            
        } catch (Exception e) {
            System.err.println("Database initialization error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Create required tables if they don't exist
     */
    private static void createTables() {
        String accountsTable = """
            CREATE TABLE IF NOT EXISTS accounts (
                accountNumber INTEGER PRIMARY KEY,
                ownerName TEXT NOT NULL,
                balance REAL NOT NULL DEFAULT 0
            )
        """;
        
        String transactionsTable = """
            CREATE TABLE IF NOT EXISTS transactions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                accountNumber INTEGER NOT NULL,
                type TEXT NOT NULL,
                amount REAL NOT NULL,
                date TEXT NOT NULL
            )
        """;
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(accountsTable);
            stmt.execute(transactionsTable);
            System.out.println("Tables created successfully!");
        } catch (SQLException e) {
            System.err.println("Error creating tables: " + e.getMessage());
        }
    }
    
    /**
     * Create a new bank account
     */
    public static boolean createAccount(int accountNumber, String ownerName, double initialDeposit) {
        // Check if account already exists
        if (accountExists(accountNumber)) {
            return false;
        }
        
        String sql = "INSERT INTO accounts (accountNumber, ownerName, balance) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, accountNumber);
            pstmt.setString(2, ownerName);
            pstmt.setDouble(3, initialDeposit);
            
            int rowsAffected = pstmt.executeUpdate();
            
            // Record initial deposit transaction if amount > 0
            if (rowsAffected > 0 && initialDeposit > 0) {
                insertTransaction(accountNumber, "DEPOSIT", initialDeposit);
            }
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if account exists
     */
    public static boolean accountExists(int accountNumber) {
        String sql = "SELECT COUNT(*) FROM accounts WHERE accountNumber = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking account: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Deposit money into account
     */
    public static boolean deposit(int accountNumber, double amount) {
        if (!accountExists(accountNumber) || amount <= 0) {
            return false;
        }
        
        String sql = "UPDATE accounts SET balance = balance + ? WHERE accountNumber = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountNumber);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                insertTransaction(accountNumber, "DEPOSIT", amount);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error depositing: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Withdraw money from account
     */
    public static boolean withdraw(int accountNumber, double amount) {
        if (!accountExists(accountNumber) || amount <= 0) {
            return false;
        }
        
        // Check if sufficient balance
        double currentBalance = getBalance(accountNumber);
        if (currentBalance < amount) {
            return false;
        }
        
        String sql = "UPDATE accounts SET balance = balance - ? WHERE accountNumber = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountNumber);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                insertTransaction(accountNumber, "WITHDRAWAL", amount);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error withdrawing: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Transfer money between accounts
     */
    public static boolean transfer(int fromAccount, int toAccount, double amount) {
        if (!accountExists(fromAccount) || !accountExists(toAccount) || amount <= 0) {
            return false;
        }
        
        // Check if sufficient balance
        double currentBalance = getBalance(fromAccount);
        if (currentBalance < amount) {
            return false;
        }
        
        try {
            // Disable auto-commit for transaction
            connection.setAutoCommit(false);
            
            // Deduct from sender
            String deductSql = "UPDATE accounts SET balance = balance - ? WHERE accountNumber = ?";
            try (PreparedStatement pstmt1 = connection.prepareStatement(deductSql)) {
                pstmt1.setDouble(1, amount);
                pstmt1.setInt(2, fromAccount);
                pstmt1.executeUpdate();
            }
            
            // Add to receiver
            String addSql = "UPDATE accounts SET balance = balance + ? WHERE accountNumber = ?";
            try (PreparedStatement pstmt2 = connection.prepareStatement(addSql)) {
                pstmt2.setDouble(1, amount);
                pstmt2.setInt(2, toAccount);
                pstmt2.executeUpdate();
            }
            
            // Record transactions
            insertTransaction(fromAccount, "TRANSFER OUT to " + toAccount, amount);
            insertTransaction(toAccount, "TRANSFER IN from " + fromAccount, amount);
            
            // Commit transaction
            connection.commit();
            connection.setAutoCommit(true);
            
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error transferring: " + e.getMessage());
            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println("Rollback error: " + ex.getMessage());
            }
            return false;
        }
    }
    
    /**
     * Get account balance
     */
    public static double getBalance(int accountNumber) {
        String sql = "SELECT balance FROM accounts WHERE accountNumber = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("balance");
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting balance: " + e.getMessage());
        }
        
        return -1;
    }
    
    /**
     * Get owner name
     */
    public static String getOwnerName(int accountNumber) {
        String sql = "SELECT ownerName FROM accounts WHERE accountNumber = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getString("ownerName");
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting owner name: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Get all transactions for an account
     */
    public static ResultSet getTransactions(int accountNumber) {
        String sql = "SELECT * FROM transactions WHERE accountNumber = ? ORDER BY id DESC";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, accountNumber);
            return pstmt.executeQuery();
            
        } catch (SQLException e) {
            System.err.println("Error getting transactions: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Get all transactions (for all accounts)
     */
    public static ResultSet getAllTransactions() {
        String sql = "SELECT * FROM transactions ORDER BY id DESC";
        
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(sql);
            
        } catch (SQLException e) {
            System.err.println("Error getting all transactions: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Insert a transaction record
     */
    private static void insertTransaction(int accountNumber, String type, double amount) {
        String sql = "INSERT INTO transactions (accountNumber, type, amount, date) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, accountNumber);
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            pstmt.setString(4, getCurrentDateTime());
            
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("Error inserting transaction: " + e.getMessage());
        }
    }
    
    /**
     * Get current date and time as formatted string
     */
    private static String getCurrentDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
