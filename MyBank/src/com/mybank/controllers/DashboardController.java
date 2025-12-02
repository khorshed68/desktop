package com.mybank.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Dashboard Controller
 * Handles navigation from the main dashboard
 */
public class DashboardController {
    
    /**
     * Navigate to Dashboard
     */
    public void showDashboard(ActionEvent event) {
        loadScene(event, "/views/Dashboard.fxml", "Dashboard - My Bank");
    }
    
    /**
     * Navigate to Create Account
     */
    public void showCreateAccount(ActionEvent event) {
        loadScene(event, "/views/CreateAccount.fxml", "Create Account - My Bank");
    }
    
    /**
     * Navigate to Deposit
     */
    public void showDeposit(ActionEvent event) {
        loadScene(event, "/views/Deposit.fxml", "Deposit Money - My Bank");
    }
    
    /**
     * Navigate to Withdraw
     */
    public void showWithdraw(ActionEvent event) {
        loadScene(event, "/views/Withdraw.fxml", "Withdraw Money - My Bank");
    }
    
    /**
     * Navigate to Transfer
     */
    public void showTransfer(ActionEvent event) {
        loadScene(event, "/views/Transfer.fxml", "Transfer Funds - My Bank");
    }
    
    /**
     * Navigate to Check Balance
     */
    public void showCheckBalance(ActionEvent event) {
        loadScene(event, "/views/CheckBalance.fxml", "Check Balance - My Bank");
    }
    
    /**
     * Navigate to Transaction History
     */
    public void showTransactionHistory(ActionEvent event) {
        loadScene(event, "/views/TransactionHistory.fxml", "Transaction History - My Bank");
    }
    
    /**
     * Helper method to load scenes
     */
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
