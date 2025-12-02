/**
 * My Bank Application Module
 * Desktop Bank Account Management System
 */
module com.mybank {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    
    opens com.mybank to javafx.fxml;
    opens com.mybank.controllers to javafx.fxml;
    
    exports com.mybank;
    exports com.mybank.controllers;
}
