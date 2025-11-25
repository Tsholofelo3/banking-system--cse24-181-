package com.makoba.banking.app;

import com.makoba.banking.dao.DBInitializer;
import com.makoba.banking.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // initialize DB and seed data
        DBInitializer.init();

        // init scene manager
        SceneManager.init(primaryStage);

        // show login screen
        SceneManager.switchTo("login.fxml");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
