# MongoDB Spring Course - 完整的 MongoDB 開發者養成課程

![Java](https://img.shields.io/badge/Java-23-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-green)
![MongoDB](https://img.shields.io/badge/MongoDB-7+-green)

## 課程概述

這是一個完整的 MongoDB 與 Spring Boot 整合開發課程，涵蓋從基礎到進階的所有主題。採用 Test-First 教學方法，透過 BDD/TDD 進行開發，並以金融、保險、電商三大領域作為實作場景。

## 為什麼要學習 MongoDB？

### NoSQL 的優勢
- **靈活的 Schema**: 文件式儲存，無需預先定義表結構
- **水平擴展**: 支援分片，輕鬆處理大規模數據
- **JSON 文件**: 與現代開發語言天然契合
- **豐富的查詢**: 支援複雜查詢、聚合、地理空間等

### Spring Data MongoDB
- 與 Spring Boot 無縫整合
- Repository 抽象，簡化資料存取
- 強大的查詢建構器
- 支援事務與聚合框架

## 技術棧

| 技術 | 版本 | 說明 |
|------|------|------|
| Java | 23 | 程式語言 |
| Spring Boot | 4.x | 應用框架 |
| MongoDB | 7.x | 資料庫 |
| Gradle | 8.x | 建置工具 |
| Testcontainers | - | 整合測試 |
| Cucumber | 8.x | BDD 測試 |

## 課程模組地圖

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        MongoDB Spring Course                             │
├─────────────────────────────────────────────────────────────────────────┤
│  Phase 1: 基礎建設                                                      │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐                                      │
│  │ M01 │ │ M02 │ │ M03 │ │ M04 │                                      │
│  │RDB  │ │NoSQL│ │環境  │ │文件 │                                      │
│  │vs   │ │全景 │ │架設 │ │思維 │                                      │
│  └─────┘ └─────┘ └─────┘ └─────┘                                      │
├─────────────────────────────────────────────────────────────────────────┤
│  Phase 2: 核心操作                                                      │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐                             │
│  │ M05 │ │ M06 │ │ M07 │ │ M08 │ │ M09 │                             │
│  │CRUD │ │Query│ │聚合 │ │驗證 │ │事務 │                             │
│  │     │ │DSL  │ │框架 │ │    │ │    │                             │
│  └─────┘ └─────┘ └─────┘ └─────┘ └─────┘                             │
├─────────────────────────────────────────────────────────────────────────┤
│  Phase 3: DDD 與進階建模                                               │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐                             │
│  │ M10 │ │ M11 │ │ M12 │ │ M13 │ │ M14 │                             │
│  │DDD  │ │多態 │ │事件 │ │CQRS │ │SAGA │                             │
│  │聚合  │ │重構 │ │溯源 │ │    │ │    │                             │
│  └─────┘ └─────┘ └─────┘ └─────┘ └─────┘                             │
├─────────────────────────────────────────────────────────────────────────┤
│  Phase 4: 效能與維運                                                    │
│  ┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐                                      │
│  │ M15 │ │ M16 │ │ M17 │ │ M18 │                                      │
│  │索引 │ │變更 │ │監控 │ │遷移 │                                      │
│  │優化 │ │串流 │ │    │ │    │                                      │
│  └─────┘ └─────┘ └─────┘ └─────┘                                      │
├─────────────────────────────────────────────────────────────────────────┤
│  Phase 5: 專題實作                                                      │
│  ┌─────┐ ┌─────┐ ┌─────┐                                              │
│  │ M19 │ │ M20 │ │ M21 │                                              │
│  │銀行 │ │保險 │ │電商 │                                              │
│  └─────┘ └─────┘ └─────┘                                              │
└─────────────────────────────────────────────────────────────────────────┘
```

## 詳細課程內容

### Phase 1: 基礎建設與思維轉換

| 模組 | 名稱 | 學習目標 |
|------|------|----------|
| M01 | RDB vs NoSQL | 理解關係型 vs 文件型資料庫的差異，建立思維轉換 |
| M02 | NoSQL 全景 | 認識 KV、文檔、圖形等 NoSQL 資料庫類型 |
| M03 | 開發環境 | 掌握 MongoDB 安裝、Docker、Testcontainers |
| M04 | 文件思維 | 學會文件導向的資料建模，內嵌 vs 引用 |

### Phase 2: Spring Data MongoDB 核心操作

| 模組 | 名稱 | 學習目標 |
|------|------|----------|
| M05 | CRUD + Repository | Spring Data MongoDB 基本操作 |
| M06 | Query DSL | MongoTemplate 複雜查詢與 Criteria |
| M07 | Aggregation | 聚合框架 Pipeline 與數據分析 |
| M08 | Validation | Schema Validation 與資料約束 |
| M09 | Transactions | 多文件 ACID 事務處理 |

### Phase 3: DDD 與進階建模

| 模組 | 名稱 | 學習目標 |
|------|------|----------|
| M10 | DDD Aggregate | 領域驅動設計與聚合根建模 |
| M11 | Polymorphism | 多態性設計與繼承策略 |
| M12 | Event Sourcing | 事件溯源模式與狀態重建 |
| M13 | CQRS | 讀寫分離架構設計 |
| M14 | SAGA | 分散式事務補償機制 |

### Phase 4: 效能與維運

| 模組 | 名稱 | 學習目標 |
|------|------|----------|
| M15 | Indexing | 索引設計與查詢優化 |
| M16 | Change Streams | 即時資料同步與 CDC |
| M17 | Observability | 監控指標與分散式追蹤 |
| M18 | Migration | 資料遷移與 Schema 演進 |

### Phase 5: 專題實作

| 模組 | 名稱 | 實作場景 |
|------|------|----------|
| M19 | Banking Capstone | 銀行帳戶管理、轉帳交易 |
| M20 | Insurance Capstone | 保單管理、理赔處理 |
| M21 | E-commerce Capstone | 訂單處理、庫存管理 |

## 專案架構

```
mongodb-tutorial/
├── build.gradle.kts           # 根建置配置
├── settings.gradle.kts        # 模組設定
├── gradle.properties          # Gradle 屬性
├── README.md                  # 專案說明
│
├── m01-rdb-vs-nosql/          # Phase 1: 基礎
│   ├── src/main/docs/         # 教學文檔
│   └── src/main/java/         # Domain Classes
│
├── m05-spring-data-crud/      # Phase 2: 核心操作
│   ├── src/main/java/
│   │   └── com/course/mongodb/
│   │       ├── domain/        # 領域類別
│   │       ├── repository/    # Repository 介面
│   │       ├── service/       # 服務層
│   │       └── controller/    # REST API
│   └── src/test/
│       └── resources/features/# BDD 測試
│
├── m10-ddd-aggregate-modeling/ # Phase 3: DDD
│   └── ...
│
├── m19-banking-capstone/       # Phase 5: 專案
│   └── ...
│
└── m21-ecommerce-capstone/    # 電商專案
    └── ...
```

## 快速開始

### 前置需求

```bash
# 檢查 Java 版本
java -version

# 檢查 Gradle 版本
gradle -version

# 檢查 Docker
docker --version
```

### 建置專案

```bash
# 克隆專案
git clone <repo-url>
cd mongodb-tutorial

# 建置（跳過測試）
./gradlew build -x test

# 執行測試
./gradlew test
```

### 執行特定模組

```bash
# 執行 m05 測試
./gradlew :m05-spring-data-crud:test

# 執行 m19 測試
./gradlew :m19-banking-capstone:test
```

## 領域類別總覽

| 模組 | 類別名稱 | 說明 |
|------|----------|------|
| M01 | Customer, Account | 客戶與帳戶 |
| M05 | BankAccount | 銀行帳戶 |
| M06 | AccountDocument, TransactionDocument | 帳戶與交易 |
| M07 | SalesReport | 銷售報告 |
| M08 | Product | 產品 |
| M09 | TransferTransaction | 轉帳交易 |
| M10 | LoanApplication, InsurancePolicy, Order | 贷款、保险、订单 |
| M11 | Payment | 支付（多態） |
| M12 | DomainEvent | 領域事件 |
| M13 | CustomerSummaryView | 客戶總覽視圖 |
| M14 | SagaLog | SAGA 日誌 |
| M15 | Account | 帳戶（含索引） |
| M16 | AuditLog | 審計日誌 |
| M17 | MetricData | 監控指標 |
| M18 | MigrationLog | 遷移日誌 |
| M19 | BankingAccount | 銀行帳戶（含交易） |
| M20 | InsurancePolicyDocument | 保單 |
| M21 | EcommerceOrder | 電商訂單 |

## REST API 端點

| 模組 | Controller | 端點 |
|------|------------|------|
| m05 | BankAccountController | `/api/bank-accounts` |
| m06 | AccountController | `/api/accounts` |
| m07 | SalesReportController | `/api/sales` |
| m08 | ProductController | `/api/products` |
| m09 | TransferTransactionController | `/api/transfers` |
| m10 | LoanApplicationController | `/api/loans` |
| m11 | PaymentController | `/api/payments` |
| m12 | DomainEventController | `/api/events` |
| m16 | AuditLogController | `/api/audit` |
| m19 | BankingAccountController | `/api/accounts` |
| m20 | InsurancePolicyController | `/api/insurance` |

## 教學方法

### Test-First (BDD/TDD)
- 使用 Cucumber 撰寫可讀的行為測試
- Given-When-Then 語法描述業務場景
- 透過測試驅動開發

### Scenario-Driven
以真實業務場景驅動學習：
- **金融場景**: 帳戶管理、轉帳、交易記錄
- **保險場景**: 保單、理赔、風險評估
- **電商場景**: 訂單、庫存、支付

### Architecture
- **OOP**: 物件導向設計
- **DDD**: 領域驅動設計
- **Hexagonal**: 六角架構
- **SOLID**: 設計原則

## 環境需求

| 需求 | 版本 | 備註 |
|------|------|------|
| Java | 23+ | 需要 JDK 23 |
| Gradle | 8.x | 包含 wrapper |
| Docker | Latest | 用於 Testcontainers |
| MongoDB | 7.x | 可用 Docker 啟動 |

### 使用 Docker 啟動 MongoDB

```bash
# 啟動 MongoDB
docker run -d -p 27017:27017 --name mongodb mongo:7

# 停止 MongoDB
docker stop mongodb

# 移除容器
docker rm mongodb
```

## 學習路徑建議

### 初學者（1-2 週）
1. M01-M04: 基礎概念與環境
2. M05-M09: 核心 CRUD 操作
3. 完成 M19 Banking Capstone

### 中級（2-3 週）
1. M10-M14: DDD 與進階建模
2. M15-M18: 效能優化
3. 完成 M20 Insurance Capstone

### 進階（2-3 週）
1. 完成 M21 E-commerce Capstone
2. 深入理解 Event Sourcing 與 CQRS
3. 實作自己的專案

## 常見問題

### Q: 為什麼選擇文件資料庫而非關係型資料庫？
A: 當數據結構頻繁變化、需要水平擴展、或數據本身是 JSON 格式時，文件資料庫是更好的選擇。

### Q: MongoDB 事務與關係型資料庫有何不同？
A: MongoDB 支援多文件事務，但需要 Replica Set 環境。建議盡量將相關數據設計在同一文檔中，減少事務需求。

### Q: 如何優化 MongoDB 查詢效能？
A: 
- 使用合適的索引
- 避免全集合掃描
- 使用投影只獲取必要欄位
- 利用聚合框架進行複雜分析

## 貢獻指南

歡迎提交 Pull Request 或 Issue！

## 授權

MIT License

---

**開始學習 MongoDB，成為專業的資料庫開發者！** 🚀
