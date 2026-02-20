package com.course.mongodb.controller;

import com.course.mongodb.domain.SalesReport;
import com.course.mongodb.repository.SalesReportRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesReportController {
    
    private final SalesReportRepository salesReportRepository;
    
    public SalesReportController(SalesReportRepository salesReportRepository) {
        this.salesReportRepository = salesReportRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<SalesReport>> getAllReports() {
        return ResponseEntity.ok(salesReportRepository.findAll());
    }
    
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<SalesReport>> getByProductId(@PathVariable String productId) {
        return ResponseEntity.ok(salesReportRepository.findByProductId(productId));
    }
}
