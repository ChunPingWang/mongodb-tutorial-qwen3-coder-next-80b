package com.course.mongodb.service;

import com.course.mongodb.domain.BankAccount;
import com.course.mongodb.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankAccountService {

    private final BankAccountRepository repository;

    public BankAccountService(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccount createAccount(String accountNumber, BigDecimal initialBalance, String customerId) {
        if (repository.existsByAccountNumber(accountNumber)) {
            throw new IllegalStateException("Account already exists: " + accountNumber);
        }
        
        BankAccount account = new BankAccount(
            accountNumber, 
            initialBalance, 
            "TWD", 
            customerId
        );
        return repository.save(account);
    }

    public Optional<BankAccount> findByAccountNumber(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }

    public List<BankAccount> findByCustomerId(String customerId) {
        return repository.findByCustomerId(customerId);
    }

    public List<BankAccount> findByStatus(BankAccount.AccountStatus status) {
        return repository.findByStatus(status);
    }

    public BankAccount deposit(String accountNumber, BigDecimal amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountNumber));
        
        if (account.getStatus() != BankAccount.AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is not active");
        }
        
        account.deposit(amount);
        return repository.save(account);
    }

    public BankAccount withdraw(String accountNumber, BigDecimal amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountNumber));
        
        if (account.getStatus() != BankAccount.AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is not active");
        }
        
        account.withdraw(amount);
        return repository.save(account);
    }

    public BankAccount freeze(String accountNumber) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountNumber));
        
        account.freeze();
        return repository.save(account);
    }
}
