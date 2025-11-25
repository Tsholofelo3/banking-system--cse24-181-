package com.makoba.banking.controller;

import com.makoba.banking.model.Customer;
import com.makoba.banking.service.AuthService;
import com.makoba.banking.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        String u = usernameField.getText();
        String p = passwordField.getText();
        if (u == null || u.isBlank() || p == null || p.isBlank()) {
            messageLabel.setText("Enter username & password");
            return;
        }
        Customer c = authService.login(u, p);
        if (c != null) {
            SceneManager.setLoggedInCustomer(c);
            SceneManager.switchTo("dashboard.fxml");
        } else {
            messageLabel.setText("Invalid username or password");
        }
    }

    @FXML
    private void handleRegister() {
        SceneManager.switchTo("register.fxml");
    }
}

