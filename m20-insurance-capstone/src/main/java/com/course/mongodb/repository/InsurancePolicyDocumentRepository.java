package com.course.mongodb.repository;

import com.course.mongodb.domain.InsurancePolicyDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InsurancePolicyDocumentRepository extends MongoRepository<InsurancePolicyDocument, String> {
    
    Optional<InsurancePolicyDocument> findByPolicyNumber(String policyNumber);
    
    List<InsurancePolicyDocument> findByCustomerId(String customerId);
}
