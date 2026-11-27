package com.expensetracker;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;


public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Personal Expense Tracker");

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/views/MainView.fxml")
        );

        Parent root = loader.load();
        Scene scene = new Scene(root,1200,800);

        primaryStage.setScene(scene);
        primaryStage.show();

    }

}
