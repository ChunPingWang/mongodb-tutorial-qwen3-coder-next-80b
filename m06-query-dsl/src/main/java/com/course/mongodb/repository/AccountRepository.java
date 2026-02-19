package com.course.mongodb.repository;

import com.course.mongodb.domain.AccountDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends MongoRepository<AccountDocument, String> {
    
    Optional<AccountDocument> findByAccountNumber(String accountNumber);
    
    List<AccountDocument> findByCustomerId(String customerId);
    
    List<AccountDocument> findByStatus(String status);
    
    List<AccountDocument> findByAccountType(String accountType);
}
