package com.course.mongodb.repository;

import com.course.mongodb.domain.BankingAccount;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BankingAccountRepository extends MongoRepository<BankingAccount, String> {
    
    Optional<BankingAccount> findByAccountNumber(String accountNumber);
    
    List<BankingAccount> findByCustomerId(String customerId);
    
    List<BankingAccount> findByStatus(String status);
}
