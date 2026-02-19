package com.course.mongodb.repository;

import com.course.mongodb.domain.TransferTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransferTransactionRepository extends MongoRepository<TransferTransaction, String> {
    
    Optional<TransferTransaction> findByTransactionId(String transactionId);
    
    List<TransferTransaction> findByFromAccountId(String fromAccountId);
    
    List<TransferTransaction> findByStatus(String status);
}
