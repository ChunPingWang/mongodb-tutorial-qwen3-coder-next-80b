package com.course.mongodb.repository;

import com.course.mongodb.domain.SalesReport;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SalesReportRepository extends MongoRepository<SalesReport, String> {
    
    List<SalesReport> findByProductId(String productId);
    
    List<SalesReport> findByReportDateBetween(LocalDateTime start, LocalDateTime end);
}
