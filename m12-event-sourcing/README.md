# M12 - Event Sourcing 事件溯源

## 學習目標

- 掌握 Event Sourcing 核心概念
- 學會使用 MongoDB 存儲事件
- 理解 CQRS 與 Event Sourcing 結合

## 文件清單

- `M12-DOC-01-Event-Sourcing-Basics.md` - 事件溯源基礎
- `M12-DOC-02-MongoDB-Events.md` - MongoDB 事件存儲
- `M12-DOC-03-Eventual-Consistency.md` - 最終一致性

## Lab 實作

### M12-LAB-01: 帳戶事件存儲

實現事件溯源:
- `DomainEvent.java` - 領域事件
- 帳戶狀態變更事件
- 交易事件

### M12-LAB-02: 事件重放

實現從事件重放重建帳戶狀態

## Domain Classes

- `DomainEvent.java` - 領域事件基類

## 執行測試

```bash
./gradlew :m12-event-sourcing:test
```
