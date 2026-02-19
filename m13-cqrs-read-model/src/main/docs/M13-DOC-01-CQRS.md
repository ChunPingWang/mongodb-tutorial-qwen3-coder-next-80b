# M13-DOC-01: CQRS 架構與 MongoDB

## CQRS Pattern

```
┌─────────────────────────────────────────────────────────────┐
│                        CQRS                                   │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│   Commands (寫)              Queries (讀)                   │
│       │                          │                          │
│       ▼                          ▼                          │
│  ┌─────────┐              ┌─────────┐                    │
│  │ Command  │              │ Query   │                    │
│  │ Handler  │              │ Handler │                    │
│  └────┬────┘              └────┬────┘                    │
│       │                        │                          │
│       ▼                        ▼                          │
│  ┌─────────┐              ┌─────────┐                    │
│  │ Write   │              │ Read    │                    │
│  │ Model   │              │ Model   │                    │
│  │(MongoDB)│              │(MongoDB)│                    │
│  └─────────┘              └─────────┘                    │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

## Read Model Projection

```java
@Document(collection = "customer_summary")
public class CustomerSummaryView {
    @Id
    private String customerId;
    private String customerName;
    private BigDecimal totalBalance;
    private List<String> accountNumbers;
    private Instant lastUpdated;
}
```
