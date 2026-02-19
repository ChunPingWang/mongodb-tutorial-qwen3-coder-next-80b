# M10-DOC-01: Aggregate Root 與 MongoDB Collection 映射

## DDD Aggregate Pattern

```
┌─────────────────────────────────────────────────────────────┐
│                    Aggregate Root                            │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  LoanApplication (Aggregate Root)                           │
│  ├── applicationId: String                                  │
│  ├── applicant: Applicant (Entity)                         │
│  ├── amount: Money (Value Object)                          │
│  ├── status: ApplicationStatus                             │
│  └── items: List<LoanItem> (Value Objects)                │
│         │                                                    │
│         ▼                                                    │
│  Collection: loan_applications                               │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

## Aggregate 邊界

```java
@Document(collection = "loan_applications")
public class LoanApplication {
    
    @Id
    private String id;
    
    private String applicationNumber;
    private Applicant applicant;
    private Money loanAmount;
    private ApplicationStatus status;
    private List<LoanItem> items;
    
    // Aggregate Root - 邊界內的一致性保證
    public void submit() {
        if (this.status != ApplicationStatus.DRAFT) {
            throw new IllegalStateException("...");
        }
        this.status = ApplicationStatus.SUBMITTED;
    }
}
```
