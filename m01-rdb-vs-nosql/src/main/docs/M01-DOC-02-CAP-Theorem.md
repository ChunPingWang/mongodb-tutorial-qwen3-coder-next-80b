# M01-DOC-02: CAP 定理與一致性模型

## CAP 定理

```
     Consistency (一致性)
           │
           │
     ┌─────┼─────┐
     │           │
     │   CAP     │  只能同時滿足 2 項
     │           │
     └─────┬─────┘
           │
           │
     Availability (可用性)
           │
           │
     Partition Tolerance (分區容錯)
```

### 三選二原則

| 組合 | 特性 | 資料庫範例 |
|------|------|-----------|
| **CA** | 單點資料庫，無分區容錯 | 傳統 RDB |
| **CP** |犧牲可用性，保證一致性 | MongoDB (分區), HBase, Redis |
| **AP** | 犧牲一致性，保證可用性 | Cassandra, DynamoDB, MongoDB |

### MongoDB 的 CAP 特性

MongoDB 預設為 **CP** (在分區時犧牲可用性)，但可透過配置調整:

```javascript
// 強一致性 (CP 模式)
db.collection.find().readPref("primary")

// 可用性優先 (AP 模式)  
db.collection.find().readPref("secondaryPreferred")
```

## ACID vs BASE

### ACID (RDB) - 傳統資料庫

| 特性 | 說明 |
|------|------|
| **Atomicity** | 原子性 - 交易全有或全無 |
| **Consistency** | 一致性 - 交易前後資料庫狀態皆合法 |
| **Isolation** | 隔離性 - 並發交易互不干擾 |
| **Durability** | 持久性 - 交易完成後資料不丟失 |

### BASE (NoSQL) - 現代分散式資料庫

| 特性 | 說明 |
|------|------|
| **Basically Available** | 基本可用 - 確保資料庫隨時可用 |
| **Soft State** | 軟狀態 - 允許資料狀態變化 |
| **Eventually Consistent** | 最終一致性 - 允許暫時不一致，最終達成一致 |

### 對比表

| 面向 | ACID | BASE |
|------|------|------|
| 資料庫 | PostgreSQL, MySQL | MongoDB, Cassandra |
| 強項 | 嚴格一致性 | 高可用性、水平擴展 |
| 弱項 | 擴展困難 | 暫時不一致 |
| 延遲 | 較高 | 低 |
| 適合場景 | 金融交易 | 社交網路、日誌 |

## 金融場景：轉帳一致性需求分析

### 轉帳業務需求

```
場景：帳戶 A 轉帳 1000 元到帳戶 B

RDB 做法:
BEGIN TRANSACTION;
  UPDATE accounts SET balance = balance - 1000 WHERE id = 'A';
  UPDATE accounts SET balance = balance + 1000 WHERE id = 'B';
  INSERT INTO transactions ...;
COMMIT;

MongoDB 做法 (單文件):
db.accounts.updateOne(
  { _id: "A", balance: { $gte: 1000 } },
  { $inc: { balance: -1000 } }
)
```

### 一致性等級選擇

| 轉帳類型 | 一致性要求 | MongoDB 配置 |
|----------|-----------|--------------|
| 同行轉帳 | 強一致性 | Write Concern: majority |
| 跨行轉帳 | 最終一致性 | Write Concern: 1, Read Concern: available |
| 小額轉帳 | 最終一致性 | Write Concern: 1 |

### Write Concern 配置

```javascript
// 強一致 - 等待大多數節點確認
db.collection.insert(doc, { w: "majority", j: true })

// 預設 - 等待主要節點確認
db.collection.insert(doc, { w: 1 })

// 最快 - 不等待確認
db.collection.insert(doc, { w: 0 })
```

## 電商場景：庫存最終一致性

### 業務場景

```
商品庫存: 10 件
並發下單: 5 人同時購買 3 件

傳統 RDB: 需要樂觀鎖或悲觀鎖
MongoDB: 使用原子操作 $inc
```

### MongoDB 實現

```javascript
// 庫存扣減 - 原子操作
db.products.updateOne(
  { _id: productId, stock: { $gte: quantity } },
  { $inc: { stock: -quantity } }
)

// 如果庫存不足，matchedCount 為 0
```

### 一致性權衡

| 場景 | 接受最終一致性？ | 原因 |
|------|-----------------|------|
| 庫存顯示 | 是 | 顯示些許延遲可接受 |
| 價格顯示 | 是 | 促銷價格短暫差異可接受 |
| 訂單狀態 | 否 | 需要即時準確 |
| 支付結果 | 否 | 必須立即確認 |

## 保險場景：保單狀態一致性

### 保單生命週期

```
┌────────┐   ┌─────────┐   ┌────────┐   ┌───────────┐
│ PENDING│──▶│ ACTIVE  │──▶│ EXPIRED │   │ CANCELLED │
└────────┘   └─────────┘   └────────┘   └───────────┘
```

### 狀態一致性要求

| 狀態 | 一致性要求 | 實現方式 |
|------|-----------|---------|
| 保單建立 | 強一致 | 寫入後立即讀取確認 |
| 保费計算 | 最終一致 | 可容忍短暫計算差異 |
| 理賠審批 | 強一致 | 需要多階段確認 |

## 總結

1. **沒有免費的午餐**: 選擇一致性意味犧牲可用性或效能
2. **業務決定**: 根據實際業務需求選擇適合的一致性模型
3. **可混合使用**: 同一系統中不同模組可使用不同策略
4. **MongoDB 彈性**: 透過 Write Concern / Read Concern 灵活配置
