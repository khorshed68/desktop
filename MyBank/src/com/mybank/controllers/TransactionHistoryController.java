package com.mybank.controllers;

import com.mybank.database.DatabaseHelper;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.ResultSet;

/**
 * Transaction History Controller
 * Handles displaying transaction history
 */
public class TransactionHistoryController {
    
    @FXML
    private TextField accountFilterField;
    
    @FXML
    private TableView<Transaction> transactionTable;
    
    @FXML
    private TableColumn<Transaction, Integer> idColumn;
    
    @FXML
    private TableColumn<Transaction, Integer> accountColumn;
    
    @FXML
    private TableColumn<Transaction, String> typeColumn;
    
    @FXML
    private TableColumn<Transaction, Double> amountColumn;
    
    @FXML
    private TableColumn<Transaction, String> dateColumn;
    
    @FXML
    private Label statusLabel;
    
    /**
     * Initialize the controller
     */
    @FXML
    public void initialize() {
        // Set up table columns
        idColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        accountColumn.setCellValueFactory(cellData -> cellData.getValue().accountNumberProperty().asObject());
        typeColumn.setCellValueFactory(cellData -> cellData.getValue().typeProperty());
        amountColumn.setCellValueFactory(cellData -> cellData.getValue().amountProperty().asObject());
        dateColumn.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        
        // Format amount column to show currency
        amountColumn.setCellFactory(column -> new javafx.scene.control.TableCell<Transaction, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText("$" + String.format("%.2f", item));
                }
            }
        });
        
        // Load all transactions by default
        loadAllTransactions();
    }
    
    /**
     * Handle Show Transactions button
     */
    @FXML
    public void handleShowTransactions(ActionEvent event) {
        statusLabel.setText("");
        String accountText = accountFilterField.getText().trim();
        
        if (accountText.isEmpty()) {
            statusLabel.setText("Please enter an account number!");
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
            return;
        }
        
        try {
            int accountNumber = Integer.parseInt(accountText);
            
            if (!DatabaseHelper.accountExists(accountNumber)) {
                statusLabel.setText("Account not found!");
                statusLabel.setStyle("-fx-text-fill: #e74c3c;");
                return;
            }
            
            loadTransactionsForAccount(accountNumber);
            statusLabel.setText("Showing transactions for account: " + accountNumber);
            statusLabel.setStyle("-fx-text-fill: #27ae60;");
            
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid account number!");
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
    }
    
    /**
     * Handle Show All button
     */
    @FXML
    public void handleShowAll(ActionEvent event) {
        accountFilterField.clear();
        loadAllTransactions();
        statusLabel.setText("Showing all transactions");
        statusLabel.setStyle("-fx-text-fill: #27ae60;");
    }
    
    /**
     * Load all transactions
     */
    private void loadAllTransactions() {
        ObservableList<Transaction> transactions = FXCollections.observableArrayList();
        
        try {
            ResultSet rs = DatabaseHelper.getAllTransactions();
            
            if (rs != null) {
                while (rs.next()) {
                    transactions.add(new Transaction(
                        rs.getInt("id"),
                        rs.getInt("accountNumber"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("date")
                    ));
                }
                rs.close();
            }
            
            transactionTable.setItems(transactions);
            
        } catch (Exception e) {
            System.err.println("Error loading transactions: " + e.getMessage());
            statusLabel.setText("Error loading transactions!");
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
    }
    
    /**
     * Load transactions for a specific account
     */
    private void loadTransactionsForAccount(int accountNumber) {
        ObservableList<Transaction> transactions = FXCollections.observableArrayList();
        
        try {
            ResultSet rs = DatabaseHelper.getTransactions(accountNumber);
            
            if (rs != null) {
                while (rs.next()) {
                    transactions.add(new Transaction(
                        rs.getInt("id"),
                        rs.getInt("accountNumber"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("date")
                    ));
                }
                rs.close();
            }
            
            transactionTable.setItems(transactions);
            
        } catch (Exception e) {
            System.err.println("Error loading transactions: " + e.getMessage());
            statusLabel.setText("Error loading transactions!");
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
    }
    
    // Navigation methods
    public void showDashboard(ActionEvent event) {
        loadScene(event, "/views/Dashboard.fxml", "Dashboard - My Bank");
    }
    
    public void showCreateAccount(ActionEvent event) {
        loadScene(event, "/views/CreateAccount.fxml", "Create Account - My Bank");
    }
    
    public void showDeposit(ActionEvent event) {
        loadScene(event, "/views/Deposit.fxml", "Deposit Money - My Bank");
    }
    
    public void showWithdraw(ActionEvent event) {
        loadScene(event, "/views/Withdraw.fxml", "Withdraw Money - My Bank");
    }
    
    public void showTransfer(ActionEvent event) {
        loadScene(event, "/views/Transfer.fxml", "Transfer Funds - My Bank");
    }
    
    public void showCheckBalance(ActionEvent event) {
        loadScene(event, "/views/CheckBalance.fxml", "Check Balance - My Bank");
    }
    
    public void showTransactionHistory(ActionEvent event) {
        loadScene(event, "/views/TransactionHistory.fxml", "Transaction History - My Bank");
    }
    
    private void loadScene(ActionEvent event, String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 1200, 700);
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            System.err.println("Error loading scene: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Transaction class for TableView
     */
    public static class Transaction {
        private final SimpleIntegerProperty id;
        private final SimpleIntegerProperty accountNumber;
        private final SimpleStringProperty type;
        private final SimpleDoubleProperty amount;
        private final SimpleStringProperty date;
        
        public Transaction(int id, int accountNumber, String type, double amount, String date) {
            this.id = new SimpleIntegerProperty(id);
            this.accountNumber = new SimpleIntegerProperty(accountNumber);
            this.type = new SimpleStringProperty(type);
            this.amount = new SimpleDoubleProperty(amount);
            this.date = new SimpleStringProperty(date);
        }
        
        public SimpleIntegerProperty idProperty() { return id; }
        public SimpleIntegerProperty accountNumberProperty() { return accountNumber; }
        public SimpleStringProperty typeProperty() { return type; }
        public SimpleDoubleProperty amountProperty() { return amount; }
        public SimpleStringProperty dateProperty() { return date; }
    }
}
