# M18 - Data Migration 資料遷移

## 學習目標

- 掌握 MongoDB 資料遷移策略
- 學會使用 Change Streams 進行遷移
- 理解版本控制與回滾

## 文件清單

- `M18-DOC-01-Migration-Strategies.md` - 遷移策略
- `M18-DOC-02-Data-Transformation.md` - 資料轉換
- `M18-DOC-03-Rollback-Strategies.md` - 回滾策略

## Lab 實作

### M18-LAB-01: Schema 遷移

實現無停機遷移:
- 新增欄位
- 欄位重命名
- 資料類型轉換

### M18-LAB-02: 資料庫遷移

從 RDB 遷移到 MongoDB:
- 資料模型轉換
- 遷移脚本
- 驗證流程

## 執行測試

```bash
./gradlew :m18-data-migration:test
```
