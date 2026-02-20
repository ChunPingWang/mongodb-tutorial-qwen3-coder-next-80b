package com.course.mongodb.controller;

import com.course.mongodb.domain.LoanApplication;
import com.course.mongodb.repository.LoanApplicationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {
    
    private final LoanApplicationRepository loanRepository;
    
    public LoanApplicationController(LoanApplicationRepository loanRepository) {
        this.loanRepository = loanRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<LoanApplication>> getAllLoans() {
        return ResponseEntity.ok(loanRepository.findAll());
    }
    
    @GetMapping("/{applicationNumber}")
    public ResponseEntity<LoanApplication> getByApplicationNumber(@PathVariable String applicationNumber) {
        return loanRepository.findByApplicationNumber(applicationNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanApplication>> getByCustomerId(@PathVariable String customerId) {
        return ResponseEntity.ok(loanRepository.findByCustomerId(customerId));
    }
}
