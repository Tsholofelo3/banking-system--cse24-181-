package com.makoba.banking.service;

import com.makoba.banking.dao.AccountDao;
import com.makoba.banking.model.Account;

public class AccountService {
    private final AccountDao dao = new AccountDao();

    public Account getAccountForCustomer(int customerId) {
        return dao.getAccountByCustomerId(customerId);
    }

    public Account getAccountById(int id) {
        return dao.getAccountById(id);
    }

    public boolean createAccountForCustomer(int customerId) {
        return dao.createAccount(customerId, 0.0);
    }

    public void updateBalance(int accountId, double newBalance) {
        dao.updateBalance(accountId, newBalance);
    }
}
