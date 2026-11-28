package com.expensetracker.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class MainController {
    @FXML
    private StackPane contentArea;


    private void showPage(String pageName){
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new Label(pageName));
    }

    @FXML
    private void showDashboard(){
        showPage("Dashboard");
    }

    @FXML
    private void showTransactions(){
        showPage("Transactions");
    }

}
