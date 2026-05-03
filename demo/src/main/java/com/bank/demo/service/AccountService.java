package com.bank.demo.service;

import com.bank.demo.model.Account;
import com.bank.demo.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // Create a new account
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get account by ID
    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    // Deposit money
    public Account deposit(Long id, Double amount) throws Exception {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new Exception("Account not found with ID: " + id));
        
        if (amount == null || amount <= 0) {
            throw new Exception("Deposit amount must be greater than zero");
        }
        
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    // Withdraw money
    public Account withdraw(Long id, Double amount) throws Exception {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new Exception("Account not found with ID: " + id));
        
        if (amount == null || amount <= 0) {
            throw new Exception("Withdrawal amount must be greater than zero");
        }
        
        if (account.getBalance() < amount) {
            throw new Exception("Insufficient funds. Current balance: $" + account.getBalance());
        }
        
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    // Check balance
    public Double checkBalance(Long id) throws Exception {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new Exception("Account not found with ID: " + id));
        return account.getBalance();
    }

    // Delete account
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    // Check if account exists
    public boolean accountExists(Long id) {
        return accountRepository.existsById(id);
    }

    // Get total count
    public long getTotalAccountCount() {
        return accountRepository.count();
    }
}