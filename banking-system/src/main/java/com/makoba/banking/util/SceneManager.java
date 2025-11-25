package com.makoba.banking.util;

import com.makoba.banking.model.Customer;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Central scene manager. All FXML are expected under:
 * /com/makoba/banking/view/<name>.fxml
 */
public final class SceneManager {
    private static Stage primaryStage;
    private static Customer loggedInCustomer;

    private SceneManager() {}

    public static void init(Stage stage) {
        primaryStage = stage;
    }

    public static void setLoggedInCustomer(Customer c) {
        loggedInCustomer = c;
    }

    public static Customer getLoggedInCustomer() {
        return loggedInCustomer;
    }

    public static void switchTo(String fxmlName) {
        if (primaryStage == null) {
            throw new IllegalStateException("SceneManager not initialized");
        }
        String resourcePath = normalize(fxmlName);
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(resourcePath));
            Parent root = loader.load();
            Scene scene = new Scene(root, 640, 480);
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load FXML: " + resourcePath, e);
        }
    }

    private static String normalize(String fxmlName) {
        if (fxmlName.startsWith("/")) return fxmlName;
        if (fxmlName.startsWith("com/") || fxmlName.startsWith("com.")) {
            return fxmlName.startsWith("/") ? fxmlName : "/" + fxmlName;
        }
        return "/com/makoba/banking/view/" + fxmlName;
    }
}
