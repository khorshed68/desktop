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
 * Create Account Controller
 * Handles creating new bank accounts
 */
public class CreateAccountController {
    
    @FXML
    private TextField accountNumberField;
    
    @FXML
    private TextField ownerNameField;
    
    @FXML
    private TextField initialDepositField;
    
    @FXML
    private Label statusLabel;
    
    /**
     * Handle Create Account button
     */
    @FXML
    public void handleCreateAccount(ActionEvent event) {
        statusLabel.setText("");
        statusLabel.setStyle("-fx-text-fill: #333333;");
        
        // Validate inputs
        String accountNumberText = accountNumberField.getText().trim();
        String ownerName = ownerNameField.getText().trim();
        String depositText = initialDepositField.getText().trim();
        
        if (accountNumberText.isEmpty()) {
            showError("Please enter an account number!");
            return;
        }
        
        if (ownerName.isEmpty()) {
            showError("Please enter the account owner name!");
            return;
        }
        
        if (depositText.isEmpty()) {
            showError("Please enter the initial deposit amount (can be 0)!");
            return;
        }
        
        try {
            int accountNumber = Integer.parseInt(accountNumberText);
            double initialDeposit = Double.parseDouble(depositText);
            
            if (accountNumber <= 0) {
                showError("Account number must be a positive number!");
                return;
            }
            
            if (initialDeposit < 0) {
                showError("Initial deposit cannot be negative!");
                return;
            }
            
            // Create account
            boolean success = DatabaseHelper.createAccount(accountNumber, ownerName, initialDeposit);
            
            if (success) {
                showSuccess("✓ Account created successfully!\nAccount Number: " + accountNumber + 
                           "\nOwner: " + ownerName + "\nInitial Balance: $" + String.format("%.2f", initialDeposit));
                clearForm();
            } else {
                showError("Failed to create account. Account number may already exist!");
            }
            
        } catch (NumberFormatException e) {
            showError("Invalid number format! Please enter valid numbers.");
        }
    }
    
    /**
     * Handle Clear Form button
     */
    @FXML
    public void handleClearForm(ActionEvent event) {
        clearForm();
        statusLabel.setText("");
    }
    
    /**
     * Clear all input fields
     */
    private void clearForm() {
        accountNumberField.clear();
        ownerNameField.clear();
        initialDepositField.clear();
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
