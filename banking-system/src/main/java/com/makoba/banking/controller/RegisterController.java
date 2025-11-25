package com.makoba.banking.controller;

import com.makoba.banking.model.Customer;
import com.makoba.banking.service.AccountService;
import com.makoba.banking.service.AuthService;
import com.makoba.banking.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final AuthService auth = new AuthService();
    private final AccountService accountService = new AccountService();

    @FXML
    private void handleRegister() {
        String u = usernameField.getText();
        String p = passwordField.getText();
        if (u == null || u.isBlank()) { messageLabel.setText("Enter username"); return; }
        if (p == null || p.isBlank()) { messageLabel.setText("Enter password"); return; }

        boolean ok = auth.register(u, p);
        if (!ok) {
            messageLabel.setText("Registration failed. Username may exist.");
            return;
        }

        Customer c = auth.login(u, p);
        if (c == null) { messageLabel.setText("Unexpected error after register"); return; }

        // create an empty account for new user
        accountService.createAccountForCustomer(c.getId());

        SceneManager.setLoggedInCustomer(c);
        SceneManager.switchTo("dashboard.fxml");
    }

    @FXML
    private void backToLogin() {
        SceneManager.switchTo("login.fxml");
    }
}
