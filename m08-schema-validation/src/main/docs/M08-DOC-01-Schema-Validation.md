# M08-DOC-01: MongoDB JSON Schema Validation

## Validation 語法

```javascript
db.createCollection("accounts", {
    validator: {
        $jsonSchema: {
            bsonType: "object",
            required: ["accountNumber", "balance", "status"],
            properties: {
                accountNumber: {
                    bsonType: "string",
                    description: "帳戶號碼"
                },
                balance: {
                    bsonType: "decimal",
                    minimum: 0,
                    description: "帳戶餘額"
                },
                status: {
                    enum: ["ACTIVE", "FROZEN", "CLOSED"],
                    description: "帳戶狀態"
                }
            }
        }
    },
    validationLevel: "strict",
    validationAction: "error"
})
```

## Spring Data MongoDB 驗證

```java
@Document(collection = "accounts")
public class Account {
    @Id
    private String id;
    
    @NotBlank
    private String accountNumber;
    
    @NotNull
    @DecimalMin("0")
    private BigDecimal balance;
    
    @NotNull
    @Pattern(regexp = "ACTIVE|FROZEN|CLOSED")
    private String status;
}
```
