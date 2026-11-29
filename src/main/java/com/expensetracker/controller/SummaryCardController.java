package com.expensetracker.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SummaryCardController {
    @FXML
    private Label cardTitle;

    @FXML
    private Label cardValue;

    public void setTitle(String title){
        cardTitle.setText(title);
    }

    public void setValue(String value){
        cardValue.setText(value);
    }
}
