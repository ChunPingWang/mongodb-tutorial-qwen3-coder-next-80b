package com.course.mongodb.controller;

import com.course.mongodb.domain.AccountDocument;
import com.course.mongodb.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    
    private final AccountService accountService;
    
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    
    @PostMapping
    public ResponseEntity<AccountDocument> createAccount(
            @RequestParam String accountNumber,
            @RequestParam String customerId,
            @RequestParam String accountType,
            @RequestParam(defaultValue = "0") BigDecimal initialBalance) {
        AccountDocument account = accountService.createAccount(accountNumber, customerId, accountType, initialBalance);
        return ResponseEntity.ok(account);
    }
    
    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountDocument> getAccount(@PathVariable String accountNumber) {
        return accountService.findByAccountNumber(accountNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AccountDocument>> getAccountsByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(accountService.findByCustomerId(customerId));
    }
    
    @GetMapping
    public ResponseEntity<List<AccountDocument>> getAllAccounts() {
        return ResponseEntity.ok(accountService.findAll());
    }
    
    @PutMapping("/{accountId}/balance")
    public ResponseEntity<AccountDocument> updateBalance(
            @PathVariable String accountId,
            @RequestParam BigDecimal newBalance) {
        AccountDocument account = accountService.updateBalance(accountId, newBalance);
        return ResponseEntity.ok(account);
    }
    
    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.noContent().build();
    }
}
