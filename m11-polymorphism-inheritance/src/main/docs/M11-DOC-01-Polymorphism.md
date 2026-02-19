# M11-DOC-01: MongoDB 多型文件策略

## Single Collection Polymorphism

```java
@Document(collection = "financial_products")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@TypeAlias("deposit")
public class DepositProduct extends FinancialProduct {
    private BigDecimal interestRate;
    private int termMonths;
}

@Document(collection = "financial_products")
@TypeAlias("fund")
public class FundProduct extends FinancialProduct {
    private BigDecimal nav;
    private int riskLevel;
}
```

## Sealed Interface

```java
sealed interface FinancialProduct permits DepositProduct, FundProduct, InsuranceProduct {
    String getProductCode();
    String getProductName();
}
```
