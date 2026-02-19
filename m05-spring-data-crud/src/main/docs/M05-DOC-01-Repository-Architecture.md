# M05-DOC-01: Spring Data MongoDB Repository 體系

## Repository 層級體系

```
┌─────────────────────────────────────────────┐
│           Repository 體系                    │
├─────────────────────────────────────────────┤
│                                              │
│  ┌─────────────────────────────────────┐    │
│  │ Repository<T, ID>                    │    │
│  │   - save(), findById(), delete()    │    │
│  └──────────────────┬──────────────────┘    │
│                     │                         │
│  ┌──────────────────▼──────────────────┐    │
│  │ MongoRepository<T, ID>               │    │
│  │   - findAll(), count(), exists()    │    │
│  └──────────────────┬──────────────────┘    │
│                     │                         │
│  ┌──────────────────▼──────────────────┐    │
│  │ MongoTemplate (低層級)               │    │
│  │   - 完全控制 Query/Update/Aggregate │    │
│  └─────────────────────────────────────┘    │
│                                              │
└─────────────────────────────────────────────┘
```

## 核心註解

### @Document
```java
@Document(collection = "accounts")
public class Account {
    @Id
    private String id;
    
    @Field("account_number")
    private String accountNumber;
    
    @Indexed
    private String status;
    
    @CompoundIndex(def = "{'accountNumber': 1, 'status': 1}")
    private String something;
}
```

### @Id vs @Field
```java
@Document(collection = "users")
public class User {
    @Id  // 映射為 _id
    private String id;
    
    @Field("user_name")  // 映射為 user_name
    private String userName;
    
    private String email;  // 映射為 email (預設)
}
```

## Repository 介面

```java
// 基本 CRUD
public interface AccountRepository extends MongoRepository<Account, String> {
    // 繼承的方法:
    // - save(entity)
    // - findById(id)
    // - findAll()
    // - delete(entity)
    // - count()
    // - existsById(id)
}

// 自訂查詢方法
public interface AccountRepository extends MongoRepository<Account, String> {
    List<Account> findByStatus(String status);
    
    Optional<Account> findByAccountNumber(String accountNumber);
    
    List<Account> findByBalanceGreaterThan(BigDecimal amount);
    
    @Query("{ 'status': ?0 }")
    List<Account> findByStatusRaw(String status);
}
```

## MongoTemplate 低層級操作

```java
@Service
public class AccountService {
    
    @Autowired
    private MongoTemplate mongoTemplate;
    
    public void saveAccount(Account account) {
        mongoTemplate.save(account);
    }
    
    public Optional<Account> findById(String id) {
        return Optional.ofNullable(mongoTemplate.findById(id, Account.class));
    }
    
    public List<Account> findByStatus(String status) {
        Query query = new Query(Criteria.where("status").is(status));
        return mongoTemplate.find(query, Account.class);
    }
    
    public long countByStatus(String status) {
        Query query = new Query(Criteria.where("status").is(status));
        return mongoTemplate.count(query, Account.class);
    }
    
    public void updateBalance(String id, BigDecimal newBalance) {
        Query query = new Query(Criteria.where("_id").is(id));
        Update update = new Update().set("balance", newBalance);
        mongoTemplate.updateFirst(query, update, Account.class);
    }
}
```

## 自訂 Repository 實作

```java
// Fragment Interface
public interface AccountRepositoryCustom {
    List<Account> findByComplexQuery(Map<String, Object> params);
    BulkOperationResult bulkUpdate(List<Account> accounts);
}

// Implementation
public class AccountRepositoryImpl implements AccountRepositoryCustom {
    
    @Autowired
    private MongoTemplate mongoTemplate;
    
    @Override
    public List<Account> findByComplexQuery(Map<String, Object> params) {
        Query query = new Query();
        params.forEach((key, value) -> 
            query.addCriteria(Criteria.where(key).is(value))
        );
        return mongoTemplate.find(query, Account.class);
    }
}

// 使用
public interface AccountRepository 
    extends MongoRepository<Account, String>, AccountRepositoryCustom {
}
```
