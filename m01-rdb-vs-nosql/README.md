# M01 - RDB vs NoSQL 思維轉換

## 學習目標

- 理解關聯式與文件式資料庫的本質差異
- 建立正確的 NoSQL 選型思維
- 掌握 CAP 定理與一致性模型

## 文件清單

- `M01-DOC-01-Data-Model-Philosophy.md` - Data Model 哲學比較
- `M01-DOC-02-CAP-Theorem.md` - CAP 定理與一致性模型
- `M01-DOC-03-Decision-Framework.md` - 選型決策框架

## Lab 實作

### M01-LAB-01: RDB vs MongoDB 比較測試

使用 Testcontainers 同時啟動 PostgreSQL + MongoDB，比較兩種資料庫的:
- 資料模型設計差異
- 查詢語法差異
- Schema 彈性差異

### M01-LAB-02: Schema Evolution 實驗

測試新增欄位時的遷移成本:
- RDB: 需要 ALTER TABLE
- MongoDB: 直接寫入

## Domain Classes

### JPA Entities (RDB)
- `Customer.java` - 客戶 Entity
- `Account.java` - 帳戶 Entity
- `Transaction.java` - 交易 Entity

### MongoDB Documents
- `CustomerDocument.java` - 客戶文件
- `AccountDocument.java` - 帳戶文件
- `TransactionDocument.java` - 交易文件

## 執行測試

```bash
./gradlew :m01-rdb-vs-nosql:test
```
