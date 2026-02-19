package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;
import java.util.List;

@Document(collection = "saga_logs")
public class SagaLog {

    @Id
    private String id;

    @Field("saga_id")
    private String sagaId;

    @Field("saga_type")
    private String sagaType;

    @Field("status")
    private SagaStatus status;

    @Field("steps")
    private List<SagaStep> steps;

    @Field("started_at")
    private Instant startedAt;

    @Field("completed_at")
    private Instant completedAt;

    public enum SagaStatus {
        RUNNING, COMPLETED, FAILED, COMPENSATING, COMPENSATED
    }

    public record SagaStep(
        String stepName,
        String serviceName,
        String status,
        String compensatingAction,
        Instant executedAt
    ) {}

    public SagaLog() {
    }

    public SagaLog(String sagaId, String sagaType) {
        this.sagaId = sagaId;
        this.sagaType = sagaType;
        this.status = SagaStatus.RUNNING;
        this.startedAt = Instant.now();
    }

    public void addStep(SagaStep step) {
        this.steps.add(step);
    }

    public void complete() {
        this.status = SagaStatus.COMPLETED;
        this.completedAt = Instant.now();
    }

    public void fail() {
        this.status = SagaStatus.FAILED;
        this.completedAt = Instant.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSagaId() { return sagaId; }
    public void setSagaId(String sagaId) { this.sagaId = sagaId; }
    public String getSagaType() { return sagaType; }
    public SagaStatus getStatus() { return status; }
    public void setStatus(SagaStatus status) { this.status = status; }
    public List<SagaStep> getSteps() { return steps; }
    public void setSteps(List<SagaStep> steps) { this.steps = steps; }
    public Instant getStartedAt() { return startedAt; }
    public Instant getCompletedAt() { return completedAt; }
    public void setCompletedAt(Instant completedAt) { this.completedAt = completedAt; }
}
