package com.course.mongodb.repository;

import com.course.mongodb.domain.SagaLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SagaLogRepository extends MongoRepository<SagaLog, String> {
    
    List<SagaLog> findBySagaId(String sagaId);
    
    List<SagaLog> findByStatus(String status);
}
