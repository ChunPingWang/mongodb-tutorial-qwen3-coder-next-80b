# M05-DOC-02: OOP 與 DDD 映射策略

## Entity vs Value Object

### Entity
- 有唯一識別 (ID)
- 生命週期可追蹤
- 可能會變化

```java
// Entity - 有 ID，會變化
@Document(collection = "accounts")
public class Account {
    @Id
    private String id;
    
    private String accountNumber;
    private BigDecimal balance;
    private AccountStatus status;
    
    public void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }
}
```

### Value Object
- 無唯一識別
- 不可變
- 可共享

```java
// Value Object - 不可變
public record Money(
    BigDecimal amount,
    String currency
) {
    public Money add(Money other) {
        return new Money(
            this.amount.add(other.amount),
            this.currency
        );
    }
}
```

## Aggregate Root 映射

```
┌─────────────────────────────────────────────┐
│  Aggregate Root → Collection                │
├─────────────────────────────────────────────┤
│                                              │
│  BankAccount (Aggregate Root)                │
│  ├── accountNumber: String                  │
│  ├── balance: BigDecimal                    │
│  ├── status: AccountStatus                  │
│  └── transactions: List<Transaction>        │
│         ↓                                    │
│  Collection: accounts                        │
│  {                                          │
│    "_id": "...",                            │
│    "accountNumber": "A001",                 │
│    "balance": 50000,                        │
│    "status": "ACTIVE",                      │
│    "transactions": [...]                     │
│  }                                          │
│                                              │
└─────────────────────────────────────────────┘
```

## Java Record 作為 Value Object

```java
@Document(collection = "bank_accounts")
public class BankAccount {
    
    @Id
    private String id;
    
    private String accountNumber;
    private Money balance;
    private AccountStatus status;
    
    public record Money(
        BigDecimal amount,
        String currency
    ) {
        public static Money zero(String currency) {
            return new Money(BigDecimal.ZERO, currency);
        }
        
        public Money add(Money other) {
            return new Money(
                this.amount.add(other.amount),
                this.currency
            );
        }
    }
    
    public enum AccountStatus {
        PENDING, ACTIVE, FROZEN, CLOSED
    }
}
```

## @PersistenceCreator

```java
@Document(collection = "accounts")
public class Account {
    
    @Id
    private String id;
    
    private String accountNumber;
    private BigDecimal balance;
    
    // 無參構造函數 (MongoDB 需要)
    public Account() {}
    
    // 有參構造函數
    public Account(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    @PersistenceCreator
    public Account(String id, String accountNumber, BigDecimal balance) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}
```

## 巢狀物件映射

```java
@Document(collection = "orders")
public class Order {
    
    @Id
    private String id;
    
    private String orderNumber;
    
    // 嵌入的 Value Object
    private ShippingAddress shippingAddress;
    
    // 嵌入的 List
    private List<OrderItem> items;
    
    public record ShippingAddress(
        String city,
        String district,
        String street,
        String zipCode
    ) {}
    
    public record OrderItem(
        String productId,
        String productName,
        int quantity,
        BigDecimal unitPrice
    ) {}
}
```

```javascript
// MongoDB 文件
{
  "_id": "...",
  "orderNumber": "ORD-001",
  "shippingAddress": {
    "city": "台北市",
    "district": "信義區",
    "street": "忠孝東路",
    "zipCode": "110"
  },
  "items": [
    { "productId": "p1", "productName": "產品A", "quantity": 2, "unitPrice": 100 }
  ]
}
```
