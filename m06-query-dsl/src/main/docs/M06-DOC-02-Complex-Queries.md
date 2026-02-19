# M06-DOC-02: 複雜查詢模式

## 巢狀文件查詢

```java
// 查詢巢狀欄位
Query query = new Query(
    Criteria.where("address.city").is("台北市")
);
```

## 陣列查詢

```java
// $elemMatch - 符合陣列中任一元素
Query query = new Query(
    Criteria.where("tags").elemMatch(
        Criteria.where("$eq").is("promo")
    )
);

// $all - 包含所有元素
Query query = new Query(
    Criteria.where("tags").all("electronics", "sale")
);

// $in - 符合任一元素
Query query = new Query(
    Criteria.where("status").in("ACTIVE", "PENDING")
);
```

## 正則表達式查詢

```java
// 不分大小寫的模糊比對
Query query = new Query(
    Criteria.where("accountNumber").regex("A00.*", "i")
);
```

## 地理空間查詢

```java
// 先建立 2dsphere 索引
mongoTemplate.indexOps(Location.class)
    .ensureIndex(GeospatialIndex("location"));

// 查詢附近地點
Query query = new Query(
    Criteria.where("location")
        .nearSphere(new Point(lng, lat))
        .maxDistance(distanceInRadians)
);
```

## 全文搜尋

```java
// 建立文字索引
mongoTemplate.indexOps(Product.class)
    .ensureIndex(TextIndex.named("name_text"));

// 文字搜尋
Query query = new Query(
    TextCriteria.forDefaultLanguage()
        .matching("智慧型手機")
);
```
