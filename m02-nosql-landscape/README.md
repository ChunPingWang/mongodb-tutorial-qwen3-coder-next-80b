# M02 - NoSQL 全景與選型

## 學習目標

- 理解各種 NoSQL 資料庫類型與適用場景
- 掌握文件資料庫、KV 資料庫、圖形資料庫的選擇原則
- 建立完整的 NoSQL 技術選型能力

## 文件清單

- `M02-DOC-01-NoSQL-Types.md` - NoSQL 資料庫類型分類
- `M02-DOC-02-Use-Cases.md` - 各類型適用場景分析
- `M02-DOC-03-MongoDB-Features.md` - MongoDB 核心特性介紹

## Lab 實作

### M02-LAB-01: 選擇正確的 NoSQL 類型

針對不同業務場景，選擇最適合的資料庫類型:
- 產品目錄 → 文件資料庫
- 會話管理 → KV 資料庫
- 社交關係 → 圖形資料庫

## 執行測試

```bash
./gradlew :m02-nosql-landscape:test
```
