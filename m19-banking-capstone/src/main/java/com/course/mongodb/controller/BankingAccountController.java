package com.course.mongodb.controller;

import com.course.mongodb.domain.BankingAccount;
import com.course.mongodb.service.BankingAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class BankingAccountController {
    
    private final BankingAccountService accountService;
    
    public BankingAccountController(BankingAccountService accountService) {
        this.accountService = accountService;
    }
    
    @PostMapping
    public ResponseEntity<BankingAccount> createAccount(
            @RequestParam String accountNumber,
            @RequestParam String customerId,
            @RequestParam String accountType) {
        BankingAccount account = accountService.createAccount(accountNumber, customerId, accountType);
        return ResponseEntity.ok(account);
    }
    
    @GetMapping("/{accountNumber}")
    public ResponseEntity<BankingAccount> getAccount(@PathVariable String accountNumber) {
        return accountService.findByAccountNumber(accountNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<BankingAccount>> getAccountsByCustomer(@PathVariable String customerId) {
        List<BankingAccount> accounts = accountService.findByCustomerId(customerId);
        return ResponseEntity.ok(accounts);
    }
    
    @PostMapping("/{accountId}/deposit")
    public ResponseEntity<BankingAccount> deposit(
            @PathVariable String accountId,
            @RequestParam BigDecimal amount) {
        BankingAccount account = accountService.deposit(accountId, amount);
        return ResponseEntity.ok(account);
    }
    
    @PostMapping("/{accountId}/withdraw")
    public ResponseEntity<BankingAccount> withdraw(
            @PathVariable String accountId,
            @RequestParam BigDecimal amount) {
        BankingAccount account = accountService.withdraw(accountId, amount);
        return ResponseEntity.ok(account);
    }
}
