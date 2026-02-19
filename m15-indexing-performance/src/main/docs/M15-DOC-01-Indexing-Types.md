# M15-DOC-01: MongoDB 索引類型全解

## 索引類型

| 類型 | 用途 | 範例 |
|------|------|------|
| Single Field | 單一欄位 | `{ age: 1 }` |
| Compound | 複合索引 | `{ age: 1, name: -1 }` |
| Multikey | 陣列欄位 | `{ tags: 1 }` |
| Text | 全文搜尋 | `{ description: "text" }` |
| Geospatial | 地理空間 | `{ location: "2dsphere" }` |
| TTL | 自動過期 | `{ createdAt: 1 }` (expireAfterSeconds) |
| Unique | 唯一性 | `{ email: 1 }` (unique: true) |

## ESR 規則

```java
// 正確順序: Equality → Sort → Range
@CompoundIndex(name = "status_created_balance", 
    def = "{'status': 1, 'createdAt': -1, 'balance': 1}")
```
