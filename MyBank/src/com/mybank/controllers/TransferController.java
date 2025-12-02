package com.mybank.controllers;

import com.mybank.database.DatabaseHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Transfer Controller
 * Handles transferring money between accounts
 */
public class TransferController {
    
    @FXML
    private TextField fromAccountField;
    
    @FXML
    private TextField toAccountField;
    
    @FXML
    private TextField transferAmountField;
    
    @FXML
    private Label statusLabel;
    
    /**
     * Handle Transfer button
     */
    @FXML
    public void handleTransfer(ActionEvent event) {
        statusLabel.setText("");
        statusLabel.setStyle("-fx-text-fill: #333333;");
        
        // Validate inputs
        String fromAccountText = fromAccountField.getText().trim();
        String toAccountText = toAccountField.getText().trim();
        String amountText = transferAmountField.getText().trim();
        
        if (fromAccountText.isEmpty()) {
            showError("Please enter the sender account number!");
            return;
        }
        
        if (toAccountText.isEmpty()) {
            showError("Please enter the receiver account number!");
            return;
        }
        
        if (amountText.isEmpty()) {
            showError("Please enter the transfer amount!");
            return;
        }
        
        try {
            int fromAccount = Integer.parseInt(fromAccountText);
            int toAccount = Integer.parseInt(toAccountText);
            double amount = Double.parseDouble(amountText);
            
            if (fromAccount == toAccount) {
                showError("Cannot transfer to the same account!");
                return;
            }
            
            if (amount <= 0) {
                showError("Transfer amount must be greater than zero!");
                return;
            }
            
            // Check if accounts exist
            if (!DatabaseHelper.accountExists(fromAccount)) {
                showError("Sender account not found! Please check the account number.");
                return;
            }
            
            if (!DatabaseHelper.accountExists(toAccount)) {
                showError("Receiver account not found! Please check the account number.");
                return;
            }
            
            // Check balance
            double currentBalance = DatabaseHelper.getBalance(fromAccount);
            if (currentBalance < amount) {
                showError("Insufficient balance!\nCurrent Balance: $" + String.format("%.2f", currentBalance) +
                         "\nRequested Amount: $" + String.format("%.2f", amount));
                return;
            }
            
            // Perform transfer
            boolean success = DatabaseHelper.transfer(fromAccount, toAccount, amount);
            
            if (success) {
                double newBalance = DatabaseHelper.getBalance(fromAccount);
                showSuccess("✓ Transfer successful!\nAmount Transferred: $" + String.format("%.2f", amount) +
                           "\nFrom Account: " + fromAccount + "\nTo Account: " + toAccount +
                           "\nNew Balance (Sender): $" + String.format("%.2f", newBalance));
                clearFields();
            } else {
                showError("Transfer failed! Please try again.");
            }
            
        } catch (NumberFormatException e) {
            showError("Invalid number format! Please enter valid numbers.");
        }
    }
    
    /**
     * Handle Clear button
     */
    @FXML
    public void handleClear(ActionEvent event) {
        clearFields();
        statusLabel.setText("");
    }
    
    /**
     * Clear all input fields
     */
    private void clearFields() {
        fromAccountField.clear();
        toAccountField.clear();
        transferAmountField.clear();
    }
    
    /**
     * Show error message
     */
    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
    }
    
    /**
     * Show success message
     */
    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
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
}
