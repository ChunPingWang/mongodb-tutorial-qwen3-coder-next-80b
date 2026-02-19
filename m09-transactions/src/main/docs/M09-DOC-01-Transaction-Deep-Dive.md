# M09-DOC-01: MongoDB Transaction 深度解析

## Transaction 運作方式

```java
@Service
public class TransferService {
    
    @Transactional
    public void transfer(String fromAccount, String toAccount, BigDecimal amount) {
        // 從 A 帳戶扣款
        Account from = accountRepo.findByAccountNumber(fromAccount)
            .orElseThrow(...);
        from.withdraw(amount);
        accountRepo.save(from);
        
        // 存入 B 帳戶
        Account to = accountRepo.findByAccountNumber(toAccount)
            .orElseThrow(...);
        to.deposit(amount);
        accountRepo.save(to);
    }
}
```

## Write Concern / Read Concern

```java
// Write Concern
mongoTemplate.setWriteConcern(WriteConcern.MAJORITY);
mongoTemplate.setWriteConcern(WriteConcern.ACKNOWLEDGED);

// Read Concern
mongoTemplate.setReadConcern(ReadConcern.MAJORITY);
mongoTemplate.setReadConcern(ReadConcern.LOCAL);
```
