package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "migration_logs")
public class MigrationLog {
    
    @Id
    private String id;
    private String migrationId;
    private String migrationName;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long recordsProcessed;
    private String errorMessage;
    
    public MigrationLog() {}
    
    public MigrationLog(String migrationName) {
        this.migrationId = "MIG-" + System.currentTimeMillis();
        this.migrationName = migrationName;
        this.status = "RUNNING";
        this.startTime = LocalDateTime.now();
    }
    
    public void markCompleted(Long recordsProcessed) {
        this.status = "COMPLETED";
        this.endTime = LocalDateTime.now();
        this.recordsProcessed = recordsProcessed;
    }
    
    public void markFailed(String errorMessage) {
        this.status = "FAILED";
        this.endTime = LocalDateTime.now();
        this.errorMessage = errorMessage;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getMigrationId() { return migrationId; }
    public void setMigrationId(String migrationId) { this.migrationId = migrationId; }
    
    public String getMigrationName() { return migrationName; }
    public void setMigrationName(String migrationName) { this.migrationName = migrationName; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    
    public Long getRecordsProcessed() { return recordsProcessed; }
    public void setRecordsProcessed(Long recordsProcessed) { this.recordsProcessed = recordsProcessed; }
    
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
