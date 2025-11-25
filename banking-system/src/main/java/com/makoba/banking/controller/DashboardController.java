package com.makoba.banking.controller;

import com.makoba.banking.model.Account;
import com.makoba.banking.model.Customer;
import com.makoba.banking.model.Transaction;
import com.makoba.banking.service.AccountService;
import com.makoba.banking.service.BankingService;
import com.makoba.banking.dao.TransactionDao;
import com.makoba.banking.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.List;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label balanceLabel;
    @FXML private ListView<String> txListView;

    private final BankingService bankingService = new BankingService();
    private final AccountService accountService = new AccountService();
    private final TransactionDao txDao = new TransactionDao();
    private Account account;

    @FXML
    public void initialize() {
        Customer c = SceneManager.getLoggedInCustomer();
        if (c == null) {
            // no logged in user; redirect to login
            SceneManager.switchTo("login.fxml");
            return;
        }
        welcomeLabel.setText("Welcome, " + c.getUsername());
        account = accountService.getAccountForCustomer(c.getId());
        if (account == null) {
            // create account if somehow missing
            accountService.createAccountForCustomer(c.getId());
            account = accountService.getAccountForCustomer(c.getId());
        }
        updateBalanceLabel();
        loadTransactions();
    }

    private void updateBalanceLabel() {
        balanceLabel.setText(String.format("Balance: P %.2f", account.getBalance()));
    }

    private void loadTransactions() {
        List<Transaction> txs = txDao.findByAccountId(account.getId());
        List<String> display = txs.stream()
                .map(t -> String.format("%s  P %.2f  (%s)", t.getType(), t.getAmount(), t.getTimestamp().toString()))
                .toList();
        txListView.setItems(FXCollections.observableArrayList(display));
    }

    @FXML private void openDeposit() { SceneManager.switchTo("deposit.fxml"); }
    @FXML private void openWithdraw() { SceneManager.switchTo("withdraw.fxml"); }
    @FXML private void openTransfer() { SceneManager.switchTo("transfer.fxml"); }
    @FXML private void handleLogout() {
        SceneManager.setLoggedInCustomer(null);
        SceneManager.switchTo("login.fxml");
    }
}
