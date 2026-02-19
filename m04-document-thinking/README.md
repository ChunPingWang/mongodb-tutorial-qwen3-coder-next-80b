# M04 - 文件思維與建模

## 學習目標

- 建立文件導向的資料建模思維
- 掌握內嵌 vs 引用 的決策原則
- 學會識別聚合根與邊界

## 文件清單

- `M04-DOC-01-Document-Thinking.md` - 文件思維介紹
- `M04-DOC-02-Embedding-vs-Referencing.md` - 內嵌 vs 引用
- `M04-DOC-03-Aggregate-Design.md` - 聚合設計原則

## Lab 實作

### M04-LAB-01: 電商訂單建模

使用文件思維設計訂單模型:
- 訂單 + 訂單明細 (內嵌)
- 訂單 + 客戶 (引用)
- 訂單 + 商品 (引用)

### M04-LAB-02: 銀行帳戶建模

使用聚合根概念設計帳戶模型:
- 帳戶 + 交易記錄 (內嵌)
- 帳戶 + 風控紀錄 (引用)

## 執行測試

```bash
./gradlew :m04-document-thinking:test
```
