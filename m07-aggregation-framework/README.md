# M07 - Aggregation Framework 聚合框架

## 學習目標

- 掌握 Aggregation Pipeline 管道操作
- 學會使用 $match, $group, $project 等 Stage
- 理解 Map-Reduce 與 Aggregation 差異

## 文件清單

- `M07-DOC-01-Pipeline-Basics.md` - 聚合管道基礎
- `M07-DOC-02-Stages-Operators.md` - Stages 與 Operators
- `M07-DOC-03-Performance-Tuning.md` - 聚合效能優化

## Lab 實作

### M07-LAB-01: 帳務分析系統

實現數據分析功能:
- 每日交易統計
- 客戶消費排行
- 帳戶餘額分佈

### M07-LAB-02: 即時儀表板

使用 Aggregation 实现实时统计:
- 熱門商品排行
- 銷售趨勢分析

## 執行測試

```bash
./gradlew :m07-aggregation-framework:test
```
