# M18-DOC-01: MongoDB Schema Migration 策略

## Migration 策略

| 策略 | 說明 | 適用場景 |
|------|------|----------|
| Eager Migration | 立即更新所有文件 | 小資料集 |
| Lazy Migration | 讀取時遷移 | 大資料集 |
| Mongock | 工具輔助 | 正式專案 |

## Mongock 使用

```java
@ChangeUnit(order = "1", id = "add-risk-score")
public class AddRiskScoreChange {
    
    @Execution
    public void execute(MongoTemplate mongoTemplate) {
        mongoTemplate.updateMulti(
            new Query(),
            new Update().set("riskScore", "UNRATED"),
            InsurancePolicy.class
        );
    }
}
```
