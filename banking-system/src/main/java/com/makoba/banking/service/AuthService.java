package com.makoba.banking.service;

import com.makoba.banking.dao.CustomerDao;
import com.makoba.banking.model.Customer;

public class AuthService {
    private final CustomerDao customerDao = new CustomerDao();

    public Customer login(String username, String password) {
        return customerDao.login(username, password);
    }

    public boolean register(String username, String password) {
        Customer c = new Customer(username, password);
        return customerDao.register(c);
    }
}

