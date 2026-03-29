package com.example.atm.service;

import com.example.atm.model.Account;
import com.example.atm.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    public Account createAccount(Account account) {
        return repository.save(account);
    }

    public double checkBalance(Long id) {
        return repository.findById(id)
                .map(Account::getBalance)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public Account deposit(Long id, double amount) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        return repository.save(acc);
    }

    public Account withdraw(Long id, double amount) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        return repository.save(acc);
    }
}
