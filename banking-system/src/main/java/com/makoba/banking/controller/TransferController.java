package com.makoba.banking.controller;

import com.makoba.banking.model.Account;
import com.makoba.banking.model.Customer;
import com.makoba.banking.service.AccountService;
import com.makoba.banking.service.BankingService;
import com.makoba.banking.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TransferController {
    @FXML private TextField receiverIdField;
    @FXML private TextField amountField;
    @FXML private Label messageLabel;

    private final AccountService accountService = new AccountService();
    private final BankingService bankingService = new BankingService();
    private Account sender;

    @FXML
    public void initialize() {
        Customer c = SceneManager.getLoggedInCustomer();
        if (c == null) { SceneManager.switchTo("login.fxml"); return; }
        sender = accountService.getAccountForCustomer(c.getId());
    }

    @FXML
    private void handleTransfer() {
        try {
            int receiverId = Integer.parseInt(receiverIdField.getText());
            double amt = Double.parseDouble(amountField.getText());
            Account receiver = accountService.getAccountById(receiverId);
            if (receiver == null) {
                messageLabel.setText("Receiver account not found");
                return;
            }
            boolean ok = bankingService.transfer(sender, receiver, amt);
            if (ok) messageLabel.setText("Transfer successful");
            else messageLabel.setText("Transfer failed (balance/invalid)");
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter numeric values");
        }
    }

    @FXML private void goBack() { SceneManager.switchTo("dashboard.fxml"); }
}
