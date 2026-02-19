# M02-DOC-01: NoSQL 四大類型全景圖

## NoSQL 資料庫分類

```
NoSQL Database
    │
    ├── Document Store (文件資料庫)
    │   ├── MongoDB
    │   ├── CouchDB
    │   └── Couchbase
    │
    ├── Key-Value Store (鍵值資料庫)
    │   ├── Redis
    │   ├── Amazon DynamoDB
    │   └── etcd
    │
    ├── Wide-Column Store (寬列資料庫)
    │   ├── Apache Cassandra
    │   ├── Google Bigtable
    │   └── HBase
    │
    └── Graph Database (圖形資料庫)
        ├── Neo4j
        ├── Amazon Neptune
        └── ArangoDB
```

## 1. Document Store (文件資料庫)

### 特性
- 儲存 JSON/BSON 文件
- 靈活的 Schema
- 豐富的查詢能力 (Ad-hoc Query)
- 支援索引和聚合

### 適用場景
- CMS 內容管理系統
- 產品目錄
- 使用者個人化資料
- 即時分析

### 代表產品
```javascript
// MongoDB 文件範例
{
  "_id": "user-001",
  "name": "張三",
  "email": "zhangsan@example.com",
  "orders": [
    { "orderId": "O001", "total": 1500 },
    { "orderId": "O002", "total": 2300 }
  ]
}
```

## 2. Key-Value Store (鍵值資料庫)

### 特性
- 簡單的 Key-Value 存取
- 極高的讀寫效能
- 記憶體優先 (In-Memory)
- 支援多種資料結構

### 適用場景
- 快取層 (Caching)
- Session 儲存
- 計數器和排行榜
- Pub/Sub 訊息

### 代表產品
```redis
# Redis 範例
SET user:001:session "{\"token\": \"abc123\", \"expires\": 1234567890}"
GET user:001:session
```

## 3. Wide-Column Store (寬列資料庫)

### 特性
- 列導向儲存
- 高寫入吞吐量
- 支援時間序列資料
- 分散式架構

### 適用場景
- IoT 感測器資料
- 交易日誌
- 分析資料倉儲
- 大規模事件記錄

### 代表產品
```cassandra
-- Cassandra CQL 範例
CREATE TABLE sensor_data (
    sensor_id text,
    timestamp timestamp,
    temperature float,
    humidity float,
    PRIMARY KEY (sensor_id, timestamp)
);
```

## 4. Graph Database (圖形資料庫)

### 特性
- 節點和邊的結構
- 高效的關係遍歷
- 複雜的關聯查詢
- 社群網路分析

### 適用場景
- 社群網路
- 推薦引擎
- 欺詐偵測
- 知識圖譜

### 代表產品
```cypher
// Neo4j Cypher 範例
CREATE (Alice:Person {name: 'Alice'})-[:KNOWS]->(Bob:Person {name: 'Bob'})
```

## 總結對比表

| 類型 | 資料模型 | 強項 | 弱項 | 代表產品 |
|------|---------|------|------|---------|
| Document | JSON/BSON | 靈活、豐富查詢 | 不適合複雜關聯 | MongoDB |
| Key-Value | Key-Value | 極速、簡單 | 查詢能力弱 | Redis |
| Wide-Column | 列儲存 | 高寫入 | 查詢靈活性低 | Cassandra |
| Graph | 節點+邊 | 關係遍歷 | 規模擴展難 | Neo4j |
