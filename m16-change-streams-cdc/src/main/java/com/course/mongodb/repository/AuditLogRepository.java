package com.course.mongodb.repository;

import com.course.mongodb.domain.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
    
    List<AuditLog> findByEntityType(String entityType);
    
    List<AuditLog> findByEntityId(String entityId);
}
