# M16 - Change Streams 變更串流

## 學習目標

- 掌握 Change Streams 實時資料同步
- 學會使用 MongoDB 實現 CDC
- 理解事件驅動架構

## 文件清單

- `M16-DOC-01-Change-Streams-Basics.md` - 變更串流基礎
- `M16-DOC-02-CDC-Patterns.md` - CDC 設計模式
- `M16-DOC-03-Real-Time-Apps.md` - 實時應用

## Lab 實作

### M16-LAB-01: 帳戶變更監控

實現即時通知:
- 帳戶餘額變更
- 帳戶狀態變更
- 通知推送

### M16-LAB-02: 資料同步

使用 Change Streams 同步資料到 ElasticSearch

## 執行測試

```bash
./gradlew :m16-change-streams-cdc:test
```
