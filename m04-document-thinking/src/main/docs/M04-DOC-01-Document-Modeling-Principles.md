# M04-DOC-01: Document 建模原則

## 核心原則

### 「一起讀取的資料，一起儲存」

```
┌─────────────────────────────────────────────────────────┐
│                    讀取模式決定儲存模式                    │
├─────────────────────────────────────────────────────────┤
│                                                          │
│  如果經常一起讀取 → 考慮嵌入                                 │
│  如果經常分開讀取 → 考慮引用                                 │
│                                                          │
└────────────────────────────────────────────────────────┘
```

## Embedding vs Referencing 決策矩陣

### 1:1 關係

```javascript
// Embedding - 適合
{
  "_id": "user-001",
  "name": "張三",
  "address": {
    "city": "台北",
    "district": "信義區",
    "street": "忠孝東路"
  }
}

// Referencing - 適合（當地址經常獨立查詢時）
{
  "_id": "user-001",
  "name": "張三",
  "addressId": "addr-001"
}
```

### 1:N 關係

```javascript
// Embedding - 適合（子文件數量少、穩定）
{
  "_id": "customer-001",
  "name": "張三",
  "accounts": [
    { "accountNumber": "A001", "balance": 10000 },
    { "accountNumber": "A002", "balance": 50000 }
  ]
}

// Referencing - 適合（子文件數量多、會增長）
{
  "_id": "customer-001",
  "name": "張三",
  "accountIds": ["acc-001", "acc-002", ...]
}
```

### N:N 關係

```javascript
// Referencing - 標準做法
{
  "_id": "student-001",
  "name": "王小明",
  "courseIds": ["course-001", "course-002"]
}

{
  "_id": "course-001",
  "name": "MongoDB 課程",
  "studentIds": ["student-001", "student-002"]
}
```

## Anti-Patterns

### 1. 過度嵌入

```javascript
// ❌ 錯誤：無限增長的陣列
{
  "_id": "order-001",
  "items": [
    { "productId": "p1", "qty": 1 },
    { "productId": "p2", "qty": 2 },
    // ... 假設有 10000 個 items
  ]
}

// ✅ 正確：獨立 Collection
{
  "_id": "order-001",
  "itemIds": ["item-001", "item-002", ...]
}
```

### 2. 應該引用時卻嵌入

```javascript
// ❌ 錯誤：重複資料
{
  "_id": "order-001",
  "items": [
    { "productName": "iPhone 15", "price": 30000 },  // 重複
    { "productName": "iPhone 15", "price": 30000 }   // 重複
  ]
}

// ✅ 正確：引用產品
{
  "_id": "order-001",
  "items": [
    { "productId": "prod-001", "qty": 2 }
  ]
}
```

## 決策檢查清單

| 問題 | 如果是 → 選擇 |
|------|--------------|
| 子文件需要獨立存取？ | Referencing |
| 子文件會無限增長？ | Referencing |
| 經常需要一起讀取？ | Embedding |
| 子文件數量穩定且少？ | Embedding |
| 需要原子更新子文件？ | Referencing |
