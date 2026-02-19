# M13 - CQRS 讀寫分離

## 學習目標

- 掌握 CQRS 模式核心概念
- 學會設計分離的讀寫模型
- 理解 MongoDB 在 CQRS 中的角色

## 文件清單

- `M13-DOC-01-CQRS-Basics.md` - CQRS 基礎
- `M13-DOC-02-Read-Model-Design.md` - 讀模型設計
- `M13-DOC-03-Synchronization.md` - 同步策略

## Lab 實作

### M13-LAB-01: 客戶總覽視圖

實現讀模型:
- `CustomerSummaryView.java` - 客戶總覽
- 帳戶餘額統計
- 交易記錄聚合

### M13-LAB-02: 讀寫同步

實現命令與查詢的同步機制

## Domain Classes

- `CustomerSummaryView.java` - 客戶總覽視圖

## 執行測試

```bash
./gradlew :m13-cqrs-read-model:test
```
