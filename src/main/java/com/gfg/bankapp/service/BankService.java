package com.gfg.bankapp.service;

import org.springframework.stereotype.Service;

@Service
public class BankService {

    public int deposit(int balance, int amount) {
        return balance + amount;
    }

    public int withdraw(int balance, int amount) {
        return balance - amount;
    }
}
