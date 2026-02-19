# M14 - SAGA 分散式事務

## 學習目標

- 掌握 SAGA 模式核心概念
- 學會使用 MongoDB 實現 SAGA
- 理解分散式事務補償機制

## 文件清單

- `M14-DOC-01-SAGA-Pattern.md` - SAGA 模式基礎
- `M14-DOC-02-Choreography.md` - 編排式 SAGA
- `M14-DOC-03-Orchestration.md` - 協調式 SAGA

## Lab 實作

### M14-LAB-01: 訂單處理 SAGA

實現分散式事務:
- 訂單建立
- 庫存扣減
- 支付處理
- 補償機制

### M14-LAB-02: SAGA 日誌

使用 MongoDB 存儲 SAGA 執行記錄:
- `SagaLog.java` - SAGA 日誌
- 異常恢復
- 狀態追蹤

## Domain Classes

- `SagaLog.java` - SAGA 執行日誌

## 執行測試

```bash
./gradlew :m14-saga-pattern:test
```
