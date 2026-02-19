# M01-DOC-03: 選型決策框架

## 何時選擇 RDB vs MongoDB

### 決策樹

```
                    ┌────────────────────┐
                    │ 需要複雜的多表關聯  │
                    │       查詢？       │
                    └─────────┬──────────┘
                              │
              ┌───────────────┴───────────────┐
              │                               │
            是                               否
              │                               │
              ▼                               ▼
    ┌─────────────────┐              ┌─────────────────┐
    │ 選擇 RDB        │              │ 資料結構是否    │
    │ (PostgreSQL)    │              │ 頻繁變化？      │
    └─────────────────┢              └────────┬────────┘
                                          │
                          ┌───────────────┴───────────────┐
                          │                               │
                        是                               否
                          │                               │
                          ▼                               ▼
                ┌─────────────────┐              ┌─────────────────┐
                │ 選擇 MongoDB    │              │ 需要水平擴展？  │
                │ (靈活 Schema)   │              └────────┬────────┘
                └─────────────────┘                       │
                                              ┌───────────┴───────────┐
                                              │                       │
                                            是                       否
                                              │                       │
                                              ▼                       ▼
                                    ┌─────────────────┐    ┌─────────────────┐
                                    │ 選擇 MongoDB    │    │ 依賴團隊熟悉度   │
                                    │ (水平擴展)      │    │ 選擇任一皆可     │
                                    └─────────────────┘    └─────────────────┘
```

### 詳細決策維度

| 維度 | 選擇 RDB | 選擇 MongoDB |
|------|---------|--------------|
| **資料結構** | 穩定、少變化 | 靈活、多變化 |
| **關聯複雜度** | 多表複雜 JOIN | 單一文件為主 |
| **一致性需求** | 強一致 (金融) | 可接受最終一致 |
| **擴展需求** | 垂直擴展足夠 | 需要水平擴展 |
| **開發速度** | 需要 Schema 設計 | 快速迭代 |
| **團隊技能** | SQL 專家 | JSON/文件專家 |

## MongoDB 適用場景

### 1. 內容管理系統 (CMS)

```javascript
// 文章文件 - 靈活的欄位
{
  "title": "MongoDB 教學",
  "content": "...",
  "author": { "name": "張三", "bio": "..." },
  "tags": ["資料庫", "MongoDB", "教學"],
  "metadata": {
    "views": 1000,
    "rating": 4.5
  },
  "versions": [
    { "v": 1, "content": "...", "updatedAt": "..." }
  ]
}
```

### 2. 目錄與目錄服務

```javascript
// 產品目錄
{
  "sku": "PROD-001",
  "name": "iPhone 15",
  "category": "手機",
  "attributes": {
    "color": ["白色", "黑色", "藍色"],
    "storage": ["128GB", "256GB", "512GB"]
  },
  "prices": [
    { "region": "TW", "currency": "TWD", "price": 29900 }
  ]
}
```

### 3. 使用者個人化資料

```javascript
// 使用者設定檔
{
  "userId": "user-001",
  "preferences": {
    "theme": "dark",
    "language": "zh-TW",
    "notifications": { "email": true, "sms": false }
  },
  "activity": {
    "lastLogin": "2024-01-15",
    "favorites": ["item-1", "item-2"]
  }
}
```

### 4. 物聯網 (IoT) 時序資料

```javascript
// 感測器讀數
{
  "sensorId": "sensor-001",
  "timestamp": ISODate("2024-01-15T10:00:00Z"),
  "metrics": {
    "temperature": 25.5,
    "humidity": 60,
    "pressure": 1013
  }
}
```

## RDB 適用場景

### 1. 金融交易系統

```sql
-- 轉帳需要強一致性和複雜驗證
BEGIN TRANSACTION;
  -- 檢查帳戶狀態
  SELECT status, balance FROM accounts WHERE id = 'A' FOR UPDATE;
  -- 驗證餘額
  -- 扣款
  UPDATE accounts SET balance = balance - 1000 WHERE id = 'A';
  -- 入帳
  UPDATE accounts SET balance = balance + 1000 WHERE id = 'B';
  -- 記錄交易
  INSERT INTO transactions ...;
COMMIT;
```

### 2. 庫存管理系統

```sql
-- 需要精確庫存控制
SELECT stock FROM products WHERE sku = 'SKU-001' FOR UPDATE;
-- 檢查是否足夠
UPDATE products SET stock = stock - 1 WHERE sku = 'SKU-001' AND stock >= 1;
-- 需要庫存流水帳
INSERT INTO stock_ledger ...;
```

### 3. 複雜報告系統

```sql
-- 多維度分析需要複雜 JOIN
SELECT 
  p.category,
  DATE_TRUNC('month', o.created_at) as month,
  SUM(oi.quantity * oi.price) as revenue
FROM orders o
JOIN order_items oi ON o.id = oi.order_id
JOIN products p ON oi.product_id = p.id
GROUP BY p.category, DATE_TRUNC('month', o.created_at);
```

## Polyglot Persistence 策略

### 混合架構範例

```
┌─────────────────────────────────────────────────────────────────┐
│                        Application                               │
└─────────────────────────────┬───────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
   ┌─────────┐          ┌───────────┐         ┌──────────┐
   │   RDB   │          │  MongoDB  │         │  Redis  │
   │ (核心)  │          │  (文件)   │         │ (快取)  │
   └────┬────┘          └─────┬─────┘         └────┬─────┘
        │                     │                    │
   帳戶餘額              客戶Profile          Session
   交易記錄              商品目錄             熱門商品
   風控規則               日誌                 計數器
```

### 銀行系統範例

| 資料類型 | 資料庫 | 原因 |
|---------|-------|------|
| 帳戶餘額 | PostgreSQL | 強一致性、金融級安全 |
| 客戶 360 | MongoDB | 靈活結構、多來源整合 |
| 交易快取 | Redis | 極低延遲、高併發 |
| 交易日誌 | Cassandra | 高寫入量、時序資料 |

### 電商系統範例

| 資料類型 | 資料庫 | 原因 |
|---------|-------|------|
| 訂單 | PostgreSQL | 複雜狀態機、強一致性 |
| 商品目錄 | MongoDB | 靈活屬性、丰富查詢 |
| 購物車 | Redis | 即時互動、低延遲 |
| 行為分析 | Cassandra | 高寫入、 時序分析 |

## 真實案例

### 案例 1: 銀行核心系統 vs 銀行 CRM

| 系統 | 資料庫選擇 | 原因 |
|------|-----------|------|
| 核心帳務 | PostgreSQL | 法規要求強一致性、複雜交易 |
| 客戶關係管理 | MongoDB | 客戶資料來源多元、靈活結構 |
| 行銷資料庫 | MongoDB | 行為資料海量、分析查詢為主 |

### 案例 2: 電子商務平台

| 模組 | 資料庫選擇 | 原因 |
|------|-----------|------|
| 會員系統 | PostgreSQL | 帳號安全、訂單關聯 |
| 商品系統 | MongoDB | 商品屬性多變、丰富搜尋 |
| 庫存系統 | MongoDB + Redis | 最終一致即可、扣減高併發 |
| 推薦系統 | MongoDB | 使用者行為靈活、即时查询 |

## 總結

### 選擇 MongoDB 當:
- 資料結構灵活或多变
- 需要快速开发迭代
- 需要水平扩展能力
- 可以接受最终一致性

### 選擇 RDB 當:
- 需要强一致性
- 有复杂的关联查询
- 需要复杂的事务支持
- 数据结构稳定

### 可以两者都用:
- 根据不同业务模块选择最适合的数据库
- 这不是非此即彼的选择
