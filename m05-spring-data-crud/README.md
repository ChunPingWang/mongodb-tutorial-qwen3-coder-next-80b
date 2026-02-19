# M05 - Spring Data MongoDB CRUD 與 Repository

## 學習目標

- 掌握 Spring Data MongoDB 基本 CRUD 操作
- 學會使用 MongoRepository 進行資料存取
- 理解 Document 映射與轉換機制

## 文件清單

- `M05-DOC-01-CRUD-Operations.md` - CRUD 操作詳解
- `M05-DOC-02-MongoRepository.md` - Repository 介面設計

## Lab 實作

### M05-LAB-01: 銀行帳戶管理

實現銀行帳戶的完整 CRUD:
- 建立帳戶
- 查詢帳戶
- 更新帳戶餘額
- 刪除帳戶

### M05-LAB-02: BDD 測試

使用 Cucumber 進行 BDD 測試:
- `bank-account.feature` - 帳戶場景測試
- `insurance-policy.feature` - 保單場景測試

## Domain Classes

- `BankAccount.java` - 銀行帳戶 Document
- `BankAccountRepository.java` - 帳戶 Repository
- `BankAccountService.java` - 帳戶 Service

## 執行測試

```bash
./gradlew :m05-spring-data-crud:test
```
