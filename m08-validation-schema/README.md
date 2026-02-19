# M08 - Validation 與 Schema 設計

## 學習目標

- 掌握 MongoDB Schema Validation
- 學會使用 JSON Schema 進行驗證
- 理解文件結構約束設計

## 文件清單

- `M08-DOC-01-Validation-Rules.md` - 驗證規則設計
- `M08-DOC-02-JSON-Schema.md` - JSON Schema 詳解
- `M08-DOC-03-Best-Practices.md` - 驗證最佳實踐

## Lab 實作

### M08-LAB-01: 資料驗證規則

為銀行帳戶添加驗證規則:
- 帳號格式驗證
- 餘額範圍約束
- 必填欄位檢查

### M08-LAB-02: 自訂驗證器

使用 Spring Validator 實現自訂驗證邏輯

## 執行測試

```bash
./gradlew :m08-validation-schema:test
```
