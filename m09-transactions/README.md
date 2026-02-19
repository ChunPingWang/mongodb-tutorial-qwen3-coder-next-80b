# M09 - Transactions 事務處理

## 學習目標

- 掌握 MongoDB Transaction 機制
- 學會使用 MongoTemplate 進行事務操作
- 理解分散式事務與 CAP 取捨

## 文件清單

- `M09-DOC-01-Transaction-Basics.md` - 事務基礎
- `M09-DOC-02-Multi-Document-ACID.md` - 多文件事務
- `M09-DOC-03-Performance-Considerations.md` - 事務效能考量

## Lab 實作

### M09-LAB-01: 轉帳交易

實現帳戶間轉帳:
- 扣款帳戶餘額減少
- 收款帳戶餘額增加
- 交易記錄建立
- 失敗回滾機制

### M09-LAB-02: 事務隔離級別

測試不同隔離級別的行為:
- Read Uncommitted
- Read Committed
- Snapshot

## 執行測試

```bash
./gradlew :m09-transactions:test
```
