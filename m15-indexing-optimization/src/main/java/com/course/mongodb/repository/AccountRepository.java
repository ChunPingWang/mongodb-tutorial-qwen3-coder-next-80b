package com.course.mongodb.repository;

import com.course.mongodb.domain.Account;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccountRepository extends MongoRepository<Account, String> {
    
    List<Account> findByCustomerId(String customerId);
    
    List<Account> findByStatus(String status);
}
