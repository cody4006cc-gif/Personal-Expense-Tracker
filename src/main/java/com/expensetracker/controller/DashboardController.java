package com.expensetracker.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML
    private Label welcomeMessage;

    @FXML
    private void initialize() {
        welcomeMessage.setText("Welcome back to your Expense Tracker!");
    }
}


