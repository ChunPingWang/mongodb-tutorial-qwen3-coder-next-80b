package com.course.mongodb.repository;

import com.course.mongodb.domain.MetricData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MetricDataRepository extends MongoRepository<MetricData, String> {
    
    List<MetricData> findByMetricName(String metricName);
}
