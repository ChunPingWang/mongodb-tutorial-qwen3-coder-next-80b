package com.course.mongodb.repository;

import com.course.mongodb.domain.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    
    Optional<Product> findByProductCode(String productCode);
    
    List<Product> findByCategory(String category);
    
    List<Product> findByNameContaining(String name);
}
