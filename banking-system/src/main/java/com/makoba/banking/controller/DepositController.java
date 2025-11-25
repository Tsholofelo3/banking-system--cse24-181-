package com.makoba.banking.controller;

import com.makoba.banking.model.Account;
import com.makoba.banking.model.Customer;
import com.makoba.banking.service.BankingService;
import com.makoba.banking.service.AccountService;
import com.makoba.banking.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DepositController {
    @FXML private TextField amountField;
    @FXML private Label messageLabel;

    private final BankingService bankingService = new BankingService();
    private final AccountService accountService = new AccountService();
    private Account account;

    @FXML
    public void initialize() {
        Customer c = SceneManager.getLoggedInCustomer();
        if (c == null) {
            SceneManager.switchTo("login.fxml");
            return;
        }
        account = accountService.getAccountForCustomer(c.getId());
    }

    @FXML
    private void handleDeposit() {
        try {
            double amt = Double.parseDouble(amountField.getText());
            boolean ok = bankingService.deposit(account, amt);
            if (ok) {
                messageLabel.setText("Deposit successful");
            } else {
                messageLabel.setText("Invalid amount");
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter numeric amount");
        }
    }

    @FXML
    private void goBack() { SceneManager.switchTo("dashboard.fxml"); }
}
