package com.course.mongodb.repository;

import com.course.mongodb.domain.InsurancePolicy;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InsurancePolicyRepository extends MongoRepository<InsurancePolicy, String> {
    
    Optional<InsurancePolicy> findByPolicyNumber(String policyNumber);
    
    List<InsurancePolicy> findByCustomerId(String customerId);
    
    List<InsurancePolicy> findByStatus(String status);
}
