# M07-DOC-01: Aggregation Pipeline 概念與階段

## Pipeline 思維

```
┌─────────────────────────────────────────────────────────────┐
│              Aggregation Pipeline                            │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  Collection                                                 │
│     │                                                       │
│     ▼                                                       │
│  ┌─────────┐    ┌─────────┐    ┌─────────┐    ┌─────────┐ │
│  │  $match │───▶│  $group │───▶│ $project │───▶│  $sort  │ │
│  │  篩選   │    │  分組   │    │  投影   │    │  排序   │ │
│  └─────────┘    └─────────┘    └─────────┘    └─────────┘ │
│     │                                                       │
│     ▼                                                       │
│  Results                                                    │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

## 核心階段

| 階段 | 功能 | SQL 對應 |
|------|------|----------|
| `$match` | 篩選文件 | WHERE |
| `$group` | 分組彙總 | GROUP BY |
| `$project` | 投影/選擇欄位 | SELECT |
| `$sort` | 排序 | ORDER BY |
| `$limit` | 限制數量 | LIMIT |
| `$skip` | 跳過數量 | OFFSET |
| `$unwind` | 展開陣列 | - |
| `$lookup` | Join 其他集合 | JOIN |
| `$facet` | 多維度分析 | - |

## Spring Data MongoDB Aggregation

```java
@Autowired
private MongoTemplate mongoTemplate;

public void monthlyReport() {
    Aggregation aggregation = Aggregation.newAggregation(
        // Stage 1: 篩選條件
        Aggregation.match(Criteria.where("status").is("COMPLETED")),
        
        // Stage 2: 按月分組
        Aggregation.group("year", "month")
            .sum("amount").as("totalAmount")
            .count().as("transactionCount")
            .avg("amount").as("avgAmount"),
        
        // Stage 3: 排序
        Aggregation.sort(Sort.Direction.DESC, "totalAmount"),
        
        // Stage 4: 投影
        Aggregation.project()
            .and("_id.year").as("year")
            .and("_id.month").as("month")
            .and("totalAmount").as("totalAmount")
            .and("transactionCount").as("count")
    );
    
    AggregationResults<MonthlyStats> results = 
        mongoTemplate.aggregate(aggregation, "transactions", MonthlyStats.class);
}
```

## $lookup (Join)

```java
Aggregation.lookup("customers", "customerId", "_id", "customerInfo")
```

對應 MongoDB:
```javascript
{
  $lookup: {
    from: "customers",
    localField: "customerId",
    foreignField: "_id",
    as: "customerInfo"
  }
}
```
