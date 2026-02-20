package com.course.mongodb.controller;

import com.course.mongodb.domain.Product;
import com.course.mongodb.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private final ProductService productService;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestParam String productCode,
            @RequestParam String name,
            @RequestParam String category,
            @RequestParam BigDecimal price,
            @RequestParam Integer stock) {
        Product product = productService.createProduct(productCode, name, category, price, stock);
        return ResponseEntity.ok(product);
    }
    
    @GetMapping("/{productCode}")
    public ResponseEntity<Product> getProduct(@PathVariable String productCode) {
        return productService.findByProductCode(productCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.findByCategory(category));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String name) {
        return ResponseEntity.ok(productService.searchByName(name));
    }
    
    @PutMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(
            @PathVariable String productId,
            @RequestParam Integer newStock) {
        Product product = productService.updateStock(productId, newStock);
        return ResponseEntity.ok(product);
    }
}
