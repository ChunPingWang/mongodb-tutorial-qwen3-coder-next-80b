package com.course.mongodb.repository;

import com.course.mongodb.domain.CustomerSummaryView;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CustomerSummaryViewRepository extends MongoRepository<CustomerSummaryView, String> {
    
    Optional<CustomerSummaryView> findByCustomerId(String customerId);
}
