# MongoDB Spring Course - 完整的 MongoDB 開發者養成課程

## 課程概述

這是一個完整的 MongoDB 與 Spring Boot 整合開發課程，涵蓋從基礎到進階的所有主題。

## 技術棧

- **Java** 23
- **Spring Boot** 4
- **MongoDB** 7+
- **Gradle** (多模組專案)
- **Testcontainers** (整合測試)
- **Cucumber** (BDD 測試)

## 課程模組

### Phase 1: 基礎建設與思維轉換
| 模組 | 名稱 | 說明 |
|------|------|------|
| M01 | RDB vs NoSQL | 關聯式與文件式資料庫思維轉換 |
| M02 | NoSQL 全景 | 各種 NoSQL 資料庫類型與選型 |
| M03 | 開發環境 | MongoDB 安裝與 Testcontainers |
| M04 | 文件思維 | 文件導向的資料建模 |

### Phase 2: Spring Data MongoDB 核心操作
| 模組 | 名稱 | 說明 |
|------|------|------|
| M05 | CRUD + Repository | 基本 CRUD 與 Spring Data |
| M06 | Query DSL | 複雜查詢與 Criteria |
| M07 | Aggregation | 聚合框架與數據分析 |
| M08 | Validation | Schema 驗證規則 |
| M09 | Transactions | 多文件事務處理 |

### Phase 3: DDD 與進階建模
| 模組 | 名稱 | 說明 |
|------|------|------|
| M10 | DDD Aggregate | 領域驅動設計與聚合建模 |
| M11 | Polymorphism | 多態性與重構 |
| M12 | Event Sourcing | 事件溯源模式 |
| M13 | CQRS | 讀寫分離架構 |
| M14 | SAGA | 分散式事務模式 |

### Phase 4: 效能與維運
| 模組 | 名稱 | 說明 |
|------|------|------|
| M15 | Indexing | 索引優化與查詢效能 |
| M16 | Change Streams | 即時資料同步與 CDC |
| M17 | Observability | 可觀測性與監控 |
| M18 | Migration | 資料遷移策略 |

### Phase 5: 專題實作
| 模組 | 名稱 | 說明 |
|------|------|------|
| M19 | Banking Capstone | 銀行系統專案 |
| M20 | Insurance Capstone | 保險系統專案 |
| M21 | E-commerce Capstone | 電商系統專案 |

## 專案結構

```
mongodb-tutorial/
├── m01-rdb-vs-nosql/          # RDB vs NoSQL 比較
├── m02-nosql-landscape/       # NoSQL 類型介紹
├── m03-environment-setup/      # 環境架設
├── m04-document-thinking/     # 文件思維
├── m05-spring-data-crud/      # CRUD 操作
├── m06-query-dsl/             # Query DSL
├── m07-aggregation-framework/ # 聚合框架
├── m08-validation-schema/     # 驗證規則
├── m09-transactions/          # 事務處理
├── m10-ddd-aggregate-modeling/ # DDD 聚合
├── m11-polymorphism-refactoring/ # 多態性
├── m12-event-sourcing/        # 事件溯源
├── m13-cqrs-read-model/       # CQRS
├── m14-saga-pattern/          # SAGA
├── m15-indexing-optimization/ # 索引優化
├── m16-change-streams-cdc/    # Change Streams
├── m17-observability-monitoring/ # 可觀測性
├── m18-data-migration/        # 資料遷移
├── m19-banking-capstone/      # 銀行專案
├── m20-insurance-capstone/    # 保險專案
└── m21-ecommerce-capstone/    # 電商專案
```

## 建置與測試

### 建置專案
```bash
./gradlew build -x test
```

### 執行測試
```bash
./gradlew test
```

### 執行特定模組測試
```bash
./gradlew :m05-spring-data-crud:test
```

## 教學方法

- **Test-First (BDD/TDD)**: 使用 Cucumber 進行行為驅動開發
- **Scenario-Driven**: 金融、保險、電商三大領域場景
- **Architecture**: OOP、DDD、六角架構、SOLID 原則

## 環境需求

- Java 23+
- Gradle 8.x
- Docker (用於 Testcontainers)

## 授權

MIT License
