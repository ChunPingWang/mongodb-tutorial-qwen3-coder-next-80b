package com.course.mongodb.controller;

import com.course.mongodb.domain.DomainEvent;
import com.course.mongodb.repository.DomainEventRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class DomainEventController {
    
    private final DomainEventRepository eventRepository;
    
    public DomainEventController(DomainEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<DomainEvent>> getAllEvents() {
        return ResponseEntity.ok(eventRepository.findAll());
    }
    
    @GetMapping("/aggregate/{aggregateId}")
    public ResponseEntity<List<DomainEvent>> getByAggregateId(@PathVariable String aggregateId) {
        return ResponseEntity.ok(eventRepository.findByAggregateId(aggregateId));
    }
}
