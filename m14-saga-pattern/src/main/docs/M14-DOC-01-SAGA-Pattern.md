# M14-DOC-01: SAGA Pattern 與 MongoDB

## Choreography vs Orchestration

```
Choreography:                    Orchestration:
                              
  Service A ───▶                  Orchestrator
      │                              │
      ▼                              ▼
  Service B ───▶              Service A ──▶ Service B ──▶ Service C
      │
      ▼
  Service C
```

## SAGA Log

```java
@Document(collection = "saga_logs")
public class SagaLog {
    @Id
    private String sagaId;
    private String sagaType;
    private SagaStatus status;
    private List<SagaStep> steps;
    private Instant startedAt;
    private Instant completedAt;
}
```
