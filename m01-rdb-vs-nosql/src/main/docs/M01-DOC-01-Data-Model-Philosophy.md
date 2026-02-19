# M01-DOC-01: Data Model 哲學比較

## 關聯式資料庫 (RDB) vs 文件資料庫 (MongoDB)

### 核心差異

| 面向 | RDB (關聯式) | MongoDB (文件式) |
|------|-------------|-----------------|
| **資料模型** | 表 (Tables) | 集合 (Collections) |
| **資料單位** | 行 (Rows) | 文件 (Documents) |
| **結構定義** | Schema-on-Write | Schema-on-Read |
| **正規化** | 高度正規化 (1NF, 2NF, 3NF) | 反正規化 (Denormalization) |
| **參照完整性** | Foreign Key 強制約束 | 手動引用或嵌入 |
| **擴展性** | 垂直擴展 (Scale Up) | 水平擴展 (Scale Out) |

### Schema-on-Write vs Schema-on-Read

#### RDB: Schema-on-Write
```
寫入資料前，必須先定義 Schema
- CREATE TABLE users (...)
- ALTER TABLE ADD COLUMN ...
- 資料不符合 Schema → 寫入失敗
```

#### MongoDB: Schema-on-Read
```
寫入資料時不強制 Schema
- Collection 不需要預先定義結構
- 同一 Collection 可包含不同結構的文件
- 讀取時由應用程式解讀資料結構
```

## 銀行帳戶 + 交易明細建模對比

### RDB 正規化模型 (3NF)

```sql
-- 客戶表
CREATE TABLE customers (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    id_card VARCHAR(18),
    created_at TIMESTAMP
);

-- 帳戶表
CREATE TABLE accounts (
    id BIGINT PRIMARY KEY,
    customer_id BIGINT REFERENCES customers(id),
    account_number VARCHAR(20) UNIQUE,
    balance DECIMAL(19,4),
    status VARCHAR(20),
    created_at TIMESTAMP
);

-- 交易明細表
CREATE TABLE transactions (
    id BIGINT PRIMARY KEY,
    account_id BIGINT REFERENCES accounts(id),
    amount DECIMAL(19,4),
    type VARCHAR(20), -- DEPOSIT, WITHDRAW, TRANSFER
    created_at TIMESTAMP
);
```

### MongoDB 文件模型

```javascript
// 客戶文件
{
    "_id": ObjectId("..."),
    "name": "張三",
    "idCard": "110101199001011234",
    "createdAt": ISODate("2024-01-01"),
    "accounts": [
        {
            "accountNumber": "A001",
            "balance": 50000.00,
            "status": "ACTIVE",
            "createdAt": ISODate("2024-01-01"),
            "transactions": [
                {
                    "amount": 50000.00,
                    "type": "DEPOSIT",
                    "createdAt": ISODate("2024-01-01T10:00:00Z")
                },
                {
                    "amount": -10000.00,
                    "type": "WITHDRAW",
                    "createdAt": ISODate("2024-01-02T14:30:00Z")
                }
            ]
        }
    ]
}
```

### 建模決策對比

| 考量點 | RDB | MongoDB |
|--------|-----|---------|
| **查詢交易** | JOIN 3 表 | 單一文件讀取 |
| **更新餘額** | 兩行 UPDATE + 事務 | 單一文件更新 |
| **新增欄位** | ALTER TABLE | 直接寫入 |
| **資料一致性** | 資料庫保證 | 應用程式負責 |
| **讀取效能** | 需要優化 JOIN | 嵌入可提升效能 |

## 圖表：Model 差異

### ER Diagram (RDB)
```
┌──────────────┐       ┌──────────────┐       ┌────────────────┐
│  customers   │       │   accounts   │       │ transactions   │
├──────────────┤       ├──────────────┤       ├────────────────┤
│ pk id        │──1:N──│ pk id        │──1:N──│ pk id          │
│    name      │       │ fk customer_id       │ fk account_id  │
│    id_card   │       │    account_number    │    amount      │
│    created_at│       │    balance           │    type        │
└──────────────┘       │    status           │    created_at  │
                       └──────────────┘       └────────────────┘
```

### Document Structure (MongoDB)
```
┌─────────────────────────────────────────────────────────────┐
│ customers                                                    │
├─────────────────────────────────────────────────────────────┤
│ {                                                            │
│   _id: ObjectId,                                            │
│   name: "張三",                                             │
│   accounts: [                                                │
│     {                                                        │
│       accountNumber: "A001",                                 │
│       balance: 50000,                                       │
│       transactions: [                                        │
│         { amount: 50000, type: "DEPOSIT" },                 │
│         { amount: -10000, type: "WITHDRAW" }                │
│       ]                                                      │
│     }                                                        │
│   ]                                                          │
│ }                                                            │
└─────────────────────────────────────────────────────────────┘
```

## 總結

1. **RDB 適合**: 複雜查詢、嚴格一致性、複雜交易
2. **MongoDB 適合**: 彈性結構、快速開發、最終一致性場景
3. **沒有最好**: 根據業務需求選擇，有時可混合使用 (Polyglot Persistence)
