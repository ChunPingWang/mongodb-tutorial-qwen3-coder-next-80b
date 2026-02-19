# M10 - DDD Aggregate 聚合建模

## 學習目標

- 掌握 Domain-Driven Design 核心概念
- 學會識別 Aggregate Root 與邊界
- 理解 MongoDB 與 DDD 的完美契合

## 文件清單

- `M10-DOC-01-DDD-Basics.md` - DDD 基礎概念
- `M10-DOC-02-Aggregate-Pattern.md` - 聚合模式
- `M10-DOC-03-MongoDB-Implementation.md` - MongoDB 實現

## Lab 實作

### M10-LAB-01: 金融業務建模

使用 DDD 思維建模:
- `LoanApplication.java` - 貸款申請 Aggregate
- `InsurancePolicy.java` - 保單 Aggregate
- `Order.java` - 訂單 Aggregate

### M10-LAB-02: 聚合邊界設計

識別正確的聚合邊界，避免過度設計

## Domain Classes

- `LoanApplication.java` - 貸款申請
- `InsurancePolicy.java` - 保險保單
- `Order.java` - 訂單

## 執行測試

```bash
./gradlew :m10-ddd-aggregate-modeling:test
```
