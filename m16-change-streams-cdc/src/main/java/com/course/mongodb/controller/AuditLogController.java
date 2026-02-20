package com.course.mongodb.controller;

import com.course.mongodb.domain.AuditLog;
import com.course.mongodb.repository.AuditLogRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditLogController {
    
    private final AuditLogRepository auditLogRepository;
    
    public AuditLogController(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<AuditLog>> getAllLogs() {
        return ResponseEntity.ok(auditLogRepository.findAll());
    }
    
    @GetMapping("/entity/{entityId}")
    public ResponseEntity<List<AuditLog>> getByEntityId(@PathVariable String entityId) {
        return ResponseEntity.ok(auditLogRepository.findByEntityId(entityId));
    }
}
