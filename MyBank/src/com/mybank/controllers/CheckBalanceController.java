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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Check Balance Controller
 * Handles checking account balances
 */
public class CheckBalanceController {
    
    @FXML
    private TextField accountNumberField;
    
    @FXML
    private Label statusLabel;
    
    @FXML
    private VBox balanceCard;
    
    @FXML
    private Label accountNumberLabel;
    
    @FXML
    private Label ownerNameLabel;
    
    @FXML
    private Label balanceLabel;
    
    /**
     * Handle Check Balance button
     */
    @FXML
    public void handleCheckBalance(ActionEvent event) {
        statusLabel.setText("");
        statusLabel.setStyle("-fx-text-fill: #333333;");
        balanceCard.setVisible(false);
        balanceCard.setManaged(false);
        
        // Validate input
        String accountNumberText = accountNumberField.getText().trim();
        
        if (accountNumberText.isEmpty()) {
            showError("Please enter an account number!");
            return;
        }
        
        try {
            int accountNumber = Integer.parseInt(accountNumberText);
            
            // Check if account exists
            if (!DatabaseHelper.accountExists(accountNumber)) {
                showError("Account not found! Please check the account number.");
                return;
            }
            
            // Get account details
            String ownerName = DatabaseHelper.getOwnerName(accountNumber);
            double balance = DatabaseHelper.getBalance(accountNumber);
            
            // Display balance card
            accountNumberLabel.setText(String.valueOf(accountNumber));
            ownerNameLabel.setText(ownerName);
            balanceLabel.setText("$" + String.format("%.2f", balance));
            
            balanceCard.setVisible(true);
            balanceCard.setManaged(true);
            
        } catch (NumberFormatException e) {
            showError("Invalid account number! Please enter a valid number.");
        }
    }
    
    /**
     * Show error message
     */
    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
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
