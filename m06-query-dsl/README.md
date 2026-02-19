# M06 - Query DSL 與複雜查詢

## 學習目標

- 掌握 MongoTemplate Query API
- 學會使用 Criteria 建構複雜查詢
- 理解分頁、排序、投影機制

## 文件清單

- `M06-DOC-01-Query-API.md` - Query API 使用指南
- `M06-DOC-02-Criteria-Builders.md` - Criteria 建構器
- `M06-DOC-03-Pagination-Sorting.md` - 分頁與排序

## Lab 實作

### M06-LAB-01: 帳戶查詢系統

實現多種查詢場景:
- 依帳戶狀態查詢
- 依餘額範圍查詢
- 複合條件查詢
- 分頁與排序

### M06-LAB-02: 動態查詢

根據用戶輸入動態組裝查詢條件

## 執行測試

```bash
./gradlew :m06-query-dsl:test
```
