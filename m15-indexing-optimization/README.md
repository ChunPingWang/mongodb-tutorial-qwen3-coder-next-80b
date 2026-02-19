# M15 - Indexing 索引優化

## 學習目標

- 掌握 MongoDB 索引類型與使用場景
- 學會分析查詢計劃進行優化
- 理解複合索引與覆蓋索引

## 文件清單

- `M15-DOC-01-Index-Types.md` - 索引類型介紹
- `M15-DOC-02-Query-Plan.md` - 查詢計劃分析
- `M15-DOC-03-Performance-Tuning.md` - 效能調優

## Lab 實作

### M15-LAB-01: 帳戶索引設計

設計高效索引:
- 帳戶ID索引
- 客戶ID索引
- 複合索引

### M15-LAB-02: 效能分析

使用 explain() 分析查詢計劃

## 執行測試

```bash
./gradlew :m15-indexing-optimization:test
```
