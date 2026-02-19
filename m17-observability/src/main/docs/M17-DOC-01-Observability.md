# M17-DOC-01: MongoDB 可觀測性三支柱

## Metrics + Logging + Tracing

```
┌─────────────────────────────────────────────┐
│         可觀測性三大支柱                        │
├─────────────────────────────────────────────┤
│                                              │
│  Metrics    │  Logging   │  Tracing        │
│  ─────────  │  ────────  │  ────────       │
│  效能指標    │  運行日誌   │  分散式追蹤     │
│  Query Time │  Slow Query │  Request Flow   │
│  Connection │  Error Log │  Span Chain     │
│                                              │
└─────────────────────────────────────────────┘
```

## Micrometer Metrics

```java
@Timed("mongodb.query.time")
public List<Account> findByStatus(String status) {
    return repository.findByStatus(status);
}
```
