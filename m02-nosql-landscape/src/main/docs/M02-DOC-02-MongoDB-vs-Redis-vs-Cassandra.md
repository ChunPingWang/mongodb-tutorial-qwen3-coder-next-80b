# M02-DOC-02: MongoDB vs Redis vs Cassandra 深度比較

## 詳細比較表

| 維度 | MongoDB | Redis | Cassandra |
|------|---------|-------|----------|
| **資料模型** | Document (BSON) | Key-Value / 多種資料結構 | Wide-Column |
| **查詢能力** | 豐富 (Ad-hoc, Aggregation) | 簡單 (Key Lookup) | CQL (類 SQL) |
| **一致性** | 可調 (Write/Read Concern) | 強一致/最終一致 | 可調 (Consistency Level) |
| **擴展方式** | Sharding | Cluster (Hash Slot) | Consistent Hashing |
| **寫入效能** | 中高 | 極高 (in-memory) | 極高 (LSM-Tree) |
| **適合場景** | 通用文件、CMS | 快取、Session | IoT 時序、日誌 |
| **交易支援** | 多文件 ACID (4.0+) | 單命令原子 / Lua | 輕量級 Batch |

## MongoDB 詳解

### 優勢
- 豐富的查詢語言和聚合框架
- 靈活的文件結構
- 完整的索引支援
- 成熟的生態系統
- 水平擴展能力

### 劣勢
- 記憶體佔用較高
- 不適合超高寫入場景
- 複雜關聯查詢需謹慎設計

### 典型場景
```javascript
// 產品目錄
db.products.find({ category: "electronics", price: { $gte: 100, $lte: 1000 } })

// 聚合分析
db.orders.aggregate([
  { $match: { status: "completed" } },
  { $group: { _id: "$productId", total: { $sum: "$amount" } } }
])
```

## Redis 詳解

### 優勢
- 極低的延遲 (記憶體級)
- 支援多種資料結構
- 發布/訂閱功能
- 豐富的 client 支援

### 劣勢
- 記憶體成本
- 資料持久化需配置
- 不適合複雜查詢

### 典型場景
```redis
# Session 儲存
SET user:session:12345 "{\"userId\": 123, \"token\": \"abc\"}"

# 計數器
INCR page:views:homepage

# 排行榜
ZADD leaderboard 100 "user1" 200 "user2"
```

## Cassandra 詳解

### 優勢
- 極高的寫入吞吐量
- 線性水平擴展
- 無單點故障
- 適合時序資料

### 劣勢
- 查詢靈活性低
- 需要預先設計資料模型
- 不支援 JOIN 和子查詢

### 典型場景
```cassandra
-- 物聯網感測器資料
INSERT INTO sensor_data (sensor_id, timestamp, temperature)
VALUES ('sensor-001', '2024-01-15 10:00:00', 25.5);

-- 時間範圍查詢
SELECT * FROM sensor_data 
WHERE sensor_id = 'sensor-001' 
AND timestamp > '2024-01-01';
```

## 選型建議

### 選擇 MongoDB 當:
- 需要靈活的文件結構
- 需要豐富的查詢能力
- 需要複雜的聚合分析
- 開發迭代速度快

### 選擇 Redis 當:
- 需要極低的延遲
- 需要快取會話資料
- 需要發布/訂閱
- 需要計數器和排行榜

### 選擇 Cassandra 當:
- 需要極高的寫入量
- 需要時間序列資料
- 查詢模式相對固定
- 需要全球分散式部署
