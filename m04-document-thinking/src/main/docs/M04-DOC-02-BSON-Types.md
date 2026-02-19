# M04-DOC-02: BSON 資料類型與 Java 映射

## BSON 類型對照表

| BSON Type | Java Type | 說明 |
|-----------|-----------|------|
| Double | Double | 64位浮點數 |
| String | String | UTF-8 字串 |
| Object | Document / Object | 巢狀文件 |
| Array | List | 陣列 |
| ObjectId | ObjectId | MongoDB 唯一 ID |
| Boolean | Boolean | true/false |
| Date | Date / LocalDateTime | 日期時間 |
| Int | Integer | 32位整數 |
| Long | Long | 64位整數 |
| Decimal128 | BigDecimal | 高精度小數 |
| BinData | byte[] | 二進制資料 |
| Null | null | 空值 |

## ObjectId

```javascript
// ObjectId 結構：12 bytes
// - 4 bytes: timestamp
// - 3 bytes: machine identifier  
// - 2 bytes: process id
// - 3 bytes: counter

{ "_id": ObjectId("507f1f77bcf86cd799439011") }
```

```java
// Java 中使用
import org.bson.types.ObjectId;

ObjectId id = new ObjectId();
String idString = id.toHexString();
```

## Date 處理

```java
import java.time.LocalDateTime;
import java.time.ZoneOffset;

// 使用 Java 8+ time API
@Document
public class Order {
    @Field("createdAt")
    private LocalDateTime createdAt;
    
    @Field("updatedAt")
    private Instant updatedAt;
}
```

```javascript
// MongoDB 儲存
{
  "createdAt": ISODate("2024-01-15T10:30:00.000Z"),
  "updatedAt": ISODate("2024-01-15T12:00:00.000Z")
}
```

## Decimal128 - 金融計算

### 為什麼不使用 Double？

```java
// ❌ Double 精度問題
double a = 0.1;
double b = 0.2;
System.out.println(a + b); // 輸出: 0.30000000000000004

// ✅ BigDecimal 精確計算
BigDecimal a = new BigDecimal("0.1");
BigDecimal b = new BigDecimal("0.2");
System.out.println(a.add(b)); // 輸出: 0.3
```

### MongoDB 配置

```java
@Document
public class Account {
    @Field("balance")
    private BigDecimal balance;
    
    @Field("interestRate")
    private BigDecimal interestRate;
}
```

```javascript
// MongoDB 使用 Decimal128
{
  "accountNumber": "A001",
  "balance": NumberDecimal("50000.00"),
  "interestRate": NumberDecimal("0.0325")
}
```

## 實作範例

```java
@Document(collection = "accounts")
public class AccountDocument {
    
    @Id
    private String id;
    
    @Field("accountNumber")
    private String accountNumber;
    
    @Field("balance")
    private BigDecimal balance;  // 金融計算使用 BigDecimal
    
    @Field("status")
    private String status;
    
    @Field("createdAt")
    private LocalDateTime createdAt;
    
    @Field("tags")
    private List<String> tags;
    
    @Field("metadata")
    private Map<String, Object> metadata;
}
```

## 映射配置

```yaml
# application.yml
spring:
  data:
    mongodb:
      field-naming-strategy: org.springframework.data.mapping.model.SnakeCaseFieldNamingStrategy
```

```java
// 自定義轉換器
@WritingConverter
public class BigDecimalToDecimal128Converter implements Converter<BigDecimal, Decimal128> {
    @Override
    public Decimal128 convert(BigDecimal source) {
        return new Decimal128(source);
    }
}
```
