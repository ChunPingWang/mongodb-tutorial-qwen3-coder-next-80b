package com.course.mongodb.service;

import com.course.mongodb.domain.AccountDocument;
import com.course.mongodb.repository.AccountRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    
    private final AccountRepository accountRepository;
    
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    
    public AccountDocument createAccount(String accountNumber, String customerId, String accountType, BigDecimal initialBalance) {
        AccountDocument account = new AccountDocument(accountNumber, customerId, accountType, initialBalance);
        return accountRepository.save(account);
    }
    
    public Optional<AccountDocument> findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }
    
    public List<AccountDocument> findByCustomerId(String customerId) {
        return accountRepository.findByCustomerId(customerId);
    }
    
    public List<AccountDocument> findByStatus(String status) {
        return accountRepository.findByStatus(status);
    }
    
    public List<AccountDocument> findAll() {
        return accountRepository.findAll();
    }
    
    public AccountDocument updateBalance(String accountId, BigDecimal newBalance) {
        Optional<AccountDocument> accountOpt = accountRepository.findById(accountId);
        if (accountOpt.isPresent()) {
            AccountDocument account = accountOpt.get();
            account.setBalance(newBalance);
            return accountRepository.save(account);
        }
        throw new RuntimeException("Account not found: " + accountId);
    }
    
    public void deleteAccount(String accountId) {
        accountRepository.deleteById(accountId);
    }
}
