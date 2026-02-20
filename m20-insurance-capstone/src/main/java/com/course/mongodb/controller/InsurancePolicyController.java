package com.course.mongodb.controller;

import com.course.mongodb.domain.InsurancePolicyDocument;
import com.course.mongodb.service.InsurancePolicyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/insurance")
public class InsurancePolicyController {
    
    private final InsurancePolicyService policyService;
    
    public InsurancePolicyController(InsurancePolicyService policyService) {
        this.policyService = policyService;
    }
    
    @PostMapping
    public ResponseEntity<InsurancePolicyDocument> createPolicy(
            @RequestParam String policyNumber,
            @RequestParam String customerId,
            @RequestParam String policyType,
            @RequestParam BigDecimal premium,
            @RequestParam BigDecimal coverageAmount) {
        InsurancePolicyDocument policy = policyService.createPolicy(policyNumber, customerId, policyType, premium, coverageAmount);
        return ResponseEntity.ok(policy);
    }
    
    @GetMapping("/{policyNumber}")
    public ResponseEntity<InsurancePolicyDocument> getPolicy(@PathVariable String policyNumber) {
        return policyService.findByPolicyNumber(policyNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<InsurancePolicyDocument>> getByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(policyService.findByCustomerId(customerId));
    }
}
