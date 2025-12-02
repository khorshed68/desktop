package com.mybank;

import com.mybank.database.DatabaseHelper;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main Application Class
 * Entry point for the My Bank Desktop Application
 */
public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        try {
            // Initialize database
            DatabaseHelper.initializeDatabase();
            
            // Load the main dashboard FXML
            Parent root = FXMLLoader.load(getClass().getResource("/views/Dashboard.fxml"));
            
            // Create scene
            Scene scene = new Scene(root, 1200, 700);
            
            // Set up stage
            primaryStage.setTitle("💼 My Bank - Desktop Bank Account Management System");
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(1000);
            primaryStage.setMinHeight(600);
            
            // Show the application
            primaryStage.show();
            
            System.out.println("Application started successfully!");
            
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void stop() {
        // Close database connection when application closes
        DatabaseHelper.closeConnection();
        System.out.println("Application closed.");
    }
    
    /**
     * Main method - application entry point
     */
    public static void main(String[] args) {
        launch(args);
    }
}
