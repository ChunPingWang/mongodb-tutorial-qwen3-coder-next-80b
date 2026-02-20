package com.course.mongodb.controller;

import com.course.mongodb.domain.TransferTransaction;
import com.course.mongodb.repository.TransferTransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transfers")
public class TransferTransactionController {
    
    private final TransferTransactionRepository transferRepository;
    
    public TransferTransactionController(TransferTransactionRepository transferRepository) {
        this.transferRepository = transferRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<TransferTransaction>> getAllTransfers() {
        return ResponseEntity.ok(transferRepository.findAll());
    }
    
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransferTransaction> getByTransactionId(@PathVariable String transactionId) {
        return transferRepository.findByTransactionId(transactionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/account/{fromAccountId}")
    public ResponseEntity<List<TransferTransaction>> getByFromAccount(@PathVariable String fromAccountId) {
        return ResponseEntity.ok(transferRepository.findByFromAccountId(fromAccountId));
    }
}
