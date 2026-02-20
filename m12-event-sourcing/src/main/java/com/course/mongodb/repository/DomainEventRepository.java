package com.course.mongodb.repository;

import com.course.mongodb.domain.DomainEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DomainEventRepository extends MongoRepository<DomainEvent, String> {
    
    List<DomainEvent> findByAggregateId(String aggregateId);
    
    List<DomainEvent> findByEventType(String eventType);
    
    List<DomainEvent> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
}
