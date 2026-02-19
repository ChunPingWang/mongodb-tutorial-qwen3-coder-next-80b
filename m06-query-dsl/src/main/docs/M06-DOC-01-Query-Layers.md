# M06-DOC-01: 查詢方法四層體系

## 四層查詢體系

```
┌─────────────────────────────────────────────────────────────┐
│                   查詢方法選擇指南                              │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  Level 1: 方法名稱推導 (最簡單)                               │
│    findByStatusAndBalanceGreaterThan()                       │
│                                                              │
│  Level 2: @Query 手寫 JSON                                   │
│    @Query("{ 'status': ?0 }")                               │
│                                                              │
│  Level 3: Criteria API 動態組合                               │
│    Criteria.where("status").is(status)                       │
│                                                              │
│  Level 4: MongoTemplate + Query 完全控制                      │
│    Query query = new Query();                                │
│    query.with(Sort.by(...));                                 │
│    query.limit(10);                                          │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

## Level 1: 方法名稱推導

```java
public interface AccountRepository extends MongoRepository<Account, String> {
    // 等同於: { 'status': status }
    List<Account> findByStatus(String status);
    
    // 等同於: { 'status': status, 'balance': { $gt: amount } }
    List<Account> findByStatusAndBalanceGreaterThan(String status, BigDecimal amount);
    
    // 等同於: { 'accountNumber': { $regex: '.*number.*', $options: 'i' } }
    List<Account> findByAccountNumberContainingIgnoreCase(String number);
    
    // 等同於: { 'balance': { $gte: min, $lte: max } }
    List<Account> findByBalanceBetween(BigDecimal min, BigDecimal max);
    
    // 支援的關鍵字: And, Or, Is, Equals, GreaterThan, LessThan, Like, etc.
}
```

## Level 2: @Query 手寫 JSON

```java
public interface AccountRepository extends MongoRepository<Account, String> {
    
    @Query("{ 'status': ?0 }")
    List<Account> findByStatusRaw(String status);
    
    @Query("{ 'balance': { $gt: ?0, $lt: ?1 } }")
    List<Account> findByBalanceRange(BigDecimal min, BigDecimal max);
    
    @Query("{ 'accountNumber': { $regex: ?0, $options: 'i' } }")
    List<Account> searchByAccountNumber(String pattern);
    
    @Query(value = "{ 'status': ?0 }", fields = "{ 'accountNumber': 1, 'balance': 1 }")
    List<Account> findStatusWithProjection(String status);
}
```

## Level 3: Criteria API 動態組合

```java
@Service
public class AccountQueryService {
    
    @Autowired
    private MongoTemplate mongoTemplate;
    
    public List<Account> searchAccounts(String status, BigDecimal minBalance, String sortBy) {
        Query query = new Query();
        
        if (status != null) {
            query.addCriteria(Criteria.where("status").is(status));
        }
        
        if (minBalance != null) {
            query.addCriteria(Criteria.where("balance").gte(minBalance));
        }
        
        if (sortBy != null) {
            query.with(Sort.by(Sort.Direction.DESC, sortBy));
        }
        
        return mongoTemplate.find(query, Account.class);
    }
}
```

## Level 4: MongoTemplate 完全控制

```java
@Service
public class AdvancedQueryService {
    
    @Autowired
    private MongoTemplate mongoTemplate;
    
    public void complexQueryExample() {
        // 建立複雜 Query
        Query query = new Query();
        
        // 多重條件
        query.addCriteria(new Criteria()
            .orOperator(
                Criteria.where("status").is("ACTIVE"),
                Criteria.where("status").is("PENDING")
            )
            .and("balance").gte(10000));
        
        // 排序
        query.with(Sort.by(
            Sort.Direction.DESC, "balance",
            Sort.Direction.ASC, "accountNumber"
        ));
        
        // 分頁
        query.skip(0).limit(10);
        
        // 只回傳特定欄位
        query.fields()
            .include("accountNumber")
            .include("balance")
            .exclude("id");
        
        List<Account> results = mongoTemplate.find(query, Account.class);
    }
}
```
