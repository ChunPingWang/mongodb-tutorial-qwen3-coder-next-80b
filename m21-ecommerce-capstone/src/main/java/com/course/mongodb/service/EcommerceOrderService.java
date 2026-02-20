package com.course.mongodb.service;

import com.course.mongodb.domain.EcommerceOrder;
import com.course.mongodb.domain.EcommerceOrder.OrderItem;
import com.course.mongodb.repository.EcommerceOrderRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class EcommerceOrderService {
    
    private final EcommerceOrderRepository orderRepository;
    
    public EcommerceOrderService(EcommerceOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    public EcommerceOrder createOrder(String orderNumber, String customerId) {
        EcommerceOrder order = new EcommerceOrder(orderNumber, customerId);
        return orderRepository.save(order);
    }
    
    public Optional<EcommerceOrder> findByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    public List<EcommerceOrder> findByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
    
    public EcommerceOrder addItem(String orderId, String productId, String productName, 
                                  int quantity, BigDecimal unitPrice) {
        Optional<EcommerceOrder> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            EcommerceOrder order = orderOpt.get();
            OrderItem item = new OrderItem(productId, productName, quantity, unitPrice);
            order.addItem(item);
            return orderRepository.save(order);
        }
        throw new RuntimeException("Order not found: " + orderId);
    }
}
