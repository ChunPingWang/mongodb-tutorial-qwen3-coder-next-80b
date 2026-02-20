package com.course.mongodb.repository;

import com.course.mongodb.domain.MigrationLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MigrationLogRepository extends MongoRepository<MigrationLog, String> {
    
    List<MigrationLog> findByStatus(String status);
}
