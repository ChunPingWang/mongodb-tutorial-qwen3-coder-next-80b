# M11 - 多態性與重構

## 學習目標

- 掌握 MongoDB 多態文檔設計
- 學會使用 Inheritance 與 Interface
- 理解 schema 演進策略

## 文件清單

- `M11-DOC-01-Polymorphism.md` - 多態性設計
- `M11-DOC-02-Inheritance-Strategies.md` - 繼承策略
- `M11-DOC-03-Schema-Evolution.md` - Schema 演進

## Lab 實作

### M11-LAB-01: 支付多態設計

實現多種支付方式:
- 信用卡支付
- 電子錢包支付
- 銀行轉帳

### M11-LAB-02: 重構為多態

從單一類型重構為多態結構

## 執行測試

```bash
./gradlew :m11-polymorphism-refactoring:test
```
