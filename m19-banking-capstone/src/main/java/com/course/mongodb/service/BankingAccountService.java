package com.course.mongodb.service;

import com.course.mongodb.domain.BankingAccount;
import com.course.mongodb.repository.BankingAccountRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankingAccountService {
    
    private final BankingAccountRepository accountRepository;
    
    public BankingAccountService(BankingAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    
    public BankingAccount createAccount(String accountNumber, String customerId, String accountType) {
        BankingAccount account = new BankingAccount(accountNumber, customerId, accountType);
        return accountRepository.save(account);
    }
    
    public Optional<BankingAccount> findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }
    
    public List<BankingAccount> findByCustomerId(String customerId) {
        return accountRepository.findByCustomerId(customerId);
    }
    
    public List<BankingAccount> findAll() {
        return accountRepository.findAll();
    }
    
    public BankingAccount deposit(String accountId, BigDecimal amount) {
        Optional<BankingAccount> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isPresent()) {
            BankingAccount account = accountOpt.get();
            account.deposit(amount);
            return accountRepository.save(account);
        }
        throw new RuntimeException("Account not found: " + accountId);
    }
    
    public BankingAccount withdraw(String accountId, BigDecimal amount) {
        Optional<BankingAccount> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isPresent()) {
            BankingAccount account = accountOpt.get();
            if (account.getBalance().compareTo(amount) < 0) {
                throw new RuntimeException("Insufficient balance");
            }
            account.withdraw(amount);
            return accountRepository.save(account);
        }
        throw new RuntimeException("Account not found: " + accountId);
    }
}
