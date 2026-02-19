# M16-DOC-01: Change Streams 原理與應用

## Change Streams vs Polling

```
Polling:                    Change Streams:
                          
定時查詢 ─────────────────> 即時推播
(浪費資源)                (高效即時)
```

## 使用方式

```java
@Autowired
private ReactiveMongoTemplate reactiveMongoTemplate;

public Flux<ChangeStreamEvent<Document>> watchCollection(String collection) {
    return reactiveMongoTemplate.changeStream(collection)
        .resumeOn(change -> true);
}
```
