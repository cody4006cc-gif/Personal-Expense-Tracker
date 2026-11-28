package com.expensetracker.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;

public class MainController {
    @FXML
    private StackPane contentArea;

    @FXML
    private void initialize() {
        showDashboard();
    }

    private Parent loadView(String pageName) throws IOException {
        URL url = getClass().getResource("/views/" + pageName + "View.fxml");
        if(url != null) {
            FXMLLoader loader = new FXMLLoader(url);
            return loader.load();
        }else{
            throw new IOException("Requested view cannot be found: " + pageName);
        }

    }


    private void showPage(String pageName){
        try{
            Parent page = loadView(pageName);
            contentArea.getChildren().clear();
            contentArea.getChildren().add(page);

        }catch(IOException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Unable to load page");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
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
