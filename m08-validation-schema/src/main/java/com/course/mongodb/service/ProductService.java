package com.course.mongodb.service;

import com.course.mongodb.domain.Product;
import com.course.mongodb.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public Product createProduct(String productCode, String name, String category, java.math.BigDecimal price, Integer stock) {
        Product product = new Product(productCode, name, category, price, stock);
        return productRepository.save(product);
    }
    
    public Optional<Product> findByProductCode(String productCode) {
        return productRepository.findByProductCode(productCode);
    }
    
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContaining(name);
    }
    
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    public Product updateStock(String productId, Integer newStock) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setStock(newStock);
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found: " + productId);
    }
}
