package com.course.mongodb.controller;

import com.course.mongodb.domain.BankAccount;
import com.course.mongodb.service.BankAccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/bank-accounts")
public class BankAccountController {
    
    private final BankAccountService bankAccountService;
    
    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }
    
    @PostMapping
    public ResponseEntity<BankAccount> createAccount(
            @RequestParam String accountNumber,
            @RequestParam String customerId,
            @RequestParam(defaultValue = "0") BigDecimal initialBalance) {
        BankAccount account = bankAccountService.createAccount(accountNumber, initialBalance, customerId);
        return ResponseEntity.ok(account);
    }
    
    @GetMapping("/{accountNumber}")
    public ResponseEntity<BankAccount> getAccount(@PathVariable String accountNumber) {
        return bankAccountService.findByAccountNumber(accountNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<BankAccount>> getAccountsByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(bankAccountService.findByCustomerId(customerId));
    }
    
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<BankAccount> deposit(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal amount) {
        BankAccount account = bankAccountService.deposit(accountNumber, amount);
        return ResponseEntity.ok(account);
    }
    
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<BankAccount> withdraw(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal amount) {
        BankAccount account = bankAccountService.withdraw(accountNumber, amount);
        return ResponseEntity.ok(account);
    }
}
