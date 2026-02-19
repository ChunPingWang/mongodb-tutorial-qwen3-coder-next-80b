# M12-DOC-01: Event Sourcing 概念與 MongoDB 實作

## Event Store 設計

```java
@Document(collection = "events")
public class DomainEvent {
    @Id
    private String id;
    
    private String aggregateId;
    private String aggregateType;
    private String eventType;
    private int version;
    private Instant timestamp;
    private Document payload;
}
```

## Event Replay

```java
public class BankAccount extends AggregateRoot {
    private BigDecimal balance;
    private int version;
    
    public void apply(DomainEvent event) {
        switch (event.getEventType()) {
            case "AccountOpened":
                // 重建狀態
                break;
            case "FundsDeposited":
                this.balance = this.balance.add(...);
                break;
        }
    }
}
```
