package com.course.mongodb.repository;

import com.course.mongodb.domain.EcommerceOrder;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EcommerceOrderRepository extends MongoRepository<EcommerceOrder, String> {
    
    Optional<EcommerceOrder> findByOrderNumber(String orderNumber);
    
    List<EcommerceOrder> findByCustomerId(String customerId);
    
    List<EcommerceOrder> findByStatus(String status);
}
