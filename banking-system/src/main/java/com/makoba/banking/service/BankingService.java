package com.makoba.banking.service;

import com.makoba.banking.dao.TransactionDao;
import com.makoba.banking.model.Account;
import com.makoba.banking.model.Transaction;

public class BankingService {
    private final AccountService accountService = new AccountService();
    private final TransactionDao transactionDAO = new TransactionDao();

    public boolean deposit(Account account, double amount) {
        if (amount <= 0) return false;
        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        accountService.updateBalance(account.getId(), newBalance);
        transactionDAO.save(new Transaction(account.getId(), "DEPOSIT", amount));
        return true;
    }

    public boolean withdraw(Account account, double amount) {
        if (amount <= 0) return false;
        if (amount > account.getBalance()) return false;
        double newBalance = account.getBalance() - amount;
        account.setBalance(newBalance);
        accountService.updateBalance(account.getId(), newBalance);
        transactionDAO.save(new Transaction(account.getId(), "WITHDRAW", amount));
        return true;
    }

    public boolean transfer(Account from, Account to, double amount) {
        if (amount <= 0) return false;
        if (from.getId() == to.getId()) return false;
        if (amount > from.getBalance()) return false;

        double newFrom = from.getBalance() - amount;
        double newTo = to.getBalance() + amount;

        from.setBalance(newFrom);
        to.setBalance(newTo);

        accountService.updateBalance(from.getId(), newFrom);
        accountService.updateBalance(to.getId(), newTo);

        transactionDAO.save(new Transaction(from.getId(), "TRANSFER_OUT", amount));
        transactionDAO.save(new Transaction(to.getId(), "TRANSFER_IN", amount));

        return true;
    }
}
