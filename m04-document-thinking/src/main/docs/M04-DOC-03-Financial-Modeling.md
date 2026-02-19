# M04-DOC-03: 金融場景建模實戰

## 案例 1: 銀行客戶 Profile

### 需求分析
- 客戶基本資料（姓名、身份證、手機、Email）
- 嵌入地址（多個地址：戶籍、通訊）
- KYC 資料（風險等級、驗證狀態）
- 關聯帳戶（多個帳戶）

### Document 設計

```javascript
{
  "_id": ObjectId("..."),
  "customerNumber": "CUST-001",
  "name": "張三",
  "idCard": "110101199001011234",
  "email": "zhangsan@example.com",
  "phone": "0912345678",
  
  // 嵌入地址 - 經常一起讀取
  "addresses": [
    {
      "type": "REGISTERED",
      "city": "台北市",
      "district": "信義區",
      "street": "忠孝東路一段100號",
      "postalCode": "110"
    },
    {
      "type": "MAILING",
      "city": "新北市",
      "district": "板橋區",
      "street": "中山路一段50號",
      "postalCode": "220"
    }
  ],
  
  // KYC 資料 - 嵌入
  "kyc": {
    "riskLevel": "MEDIUM",
    "verifiedAt": ISODate("2024-01-01"),
    "verificationMethod": "ONLINE",
    "lastReviewDate": ISODate("2024-06-01")
  },
  
  // 風險相關 - 嵌入
  "riskProfile": {
    "riskTolerance": "MODERATE",
    "investmentExperience": ["STOCK", "FUND", "BOND"],
    "annualIncome": 1200000
  },
  
  // 帳戶 ID 列表 - 引用
  "accountIds": ["acc-001", "acc-002"],
  
  "createdAt": ISODate("2023-01-01"),
  "updatedAt": ISODate("2024-01-15")
}
```

### Java 實作

```java
@Document(collection = "customers")
public class CustomerDocument {
    
    @Id
    private String id;
    
    @Field("customerNumber")
    private String customerNumber;
    
    @Field("name")
    private String name;
    
    @Field("addresses")
    private List<Address> addresses;
    
    @Field("kyc")
    private KycInfo kyc;
    
    @Field("riskProfile")
    private RiskProfile riskProfile;
    
    @Field("accountIds")
    private List<String> accountIds;
}

public record Address(
    String type,
    String city,
    String district,
    String street,
    String postalCode
) {}

public record KycInfo(
    String riskLevel,
    LocalDateTime verifiedAt,
    String verificationMethod,
    LocalDateTime lastReviewDate
) {}
```

## 案例 2: 保險保單

### 需求分析
- 保單基本資料（保單號碼、險種、狀態）
- 嵌入被保險人資訊
- 嵌入保障項目（多個項目）
- 引用理賠記錄（獨立的 Collection）

### Document 設計

```javascript
{
  "_id": ObjectId("..."),
  "policyNumber": "POL-2024-001",
  "productCode": "HLF-001",
  "productName": "壽險",
  "status": "ACTIVE",
  
  // 被保險人 - 嵌入
  "insured": {
    "name": "王小明",
    "idCard": "110101199001011234",
    "birthDate": ISODate("1990-01-01"),
    "gender": "M"
  },
  
  // 保障項目 - 嵌入陣列
  "coverages": [
    {
      "code": "DEATH",
      "name": "壽險理賠",
      "sumInsured": 5000000,
      "premium": 15000
    },
    {
      "code": "TPD",
      "name": "完全失能",
      "sumInsured": 5000000,
      "premium": 5000
    }
  ],
  
  // 繳費資訊
  "premium": {
    "amount": 20000,
    "frequency": "YEARLY",
    "nextDueDate": ISODate("2025-01-01")
  },
  
  // 理賠記錄 - 引用
  "claimIds": ["claim-001", "claim-002"],
  
  "effectiveDate": ISODate("2024-01-01"),
  "expiryDate": ISODate("2034-01-01"),
  "createdAt": ISODate("2024-01-01"),
  "updatedAt": ISODate("2024-01-15")
}
```

## 案例 3: 電商商品目錄

### 需求分析
- 商品基本資料（名稱、描述、分類）
- 嵌入規格變體（顏色、尺寸）
- 嵌入價格歷史
- 引用評價（獨立的 Collection）

### Document 設計

```javascript
{
  "_id": ObjectId("..."),
  "sku": "IPHONE15-256-BLK",
  "name": "iPhone 15 256GB 黑色",
  "category": "手機",
  "brand": "Apple",
  "description": "最新款 iPhone...",
  
  // 規格變體 - 嵌入
  "variants": [
    {
      "color": "黑色",
      "storage": "256GB",
      "price": 29900,
      "stock": 100
    },
    {
      "color": "白色",
      "storage": "256GB",
      "price": 29900,
      "stock": 150
    }
  ],
  
  // 標籤
  "tags": ["智慧手機", "5G", "Apple"],
  
  // 評價 - 引用
  "reviewIds": ["review-001", "review-002"],
  
  // 平均評分 - 冗餘儲存以提升效能
  "rating": {
    "average": 4.5,
    "count": 1000
  },
  
  "status": "ACTIVE",
  "createdAt": ISODate("2023-09-15"),
  "updatedAt": ISODate("2024-01-15")
}
```

## 建模總結

| 場景 | 嵌入 | 引用 |
|------|------|------|
| 銀行客戶 + 地址 | ✅ | |
| 銀行客戶 + 帳戶 | | ✅ (帳戶可能獨立查詢) |
| 保單 + 保障項目 | ✅ | |
| 保單 + 理賠記錄 | | ✅ (理賠記錄會增長) |
| 商品 + 規格變體 | ✅ (數量有限) | |
| 商品 + 評價 | | ✅ (數量可能很多) |
