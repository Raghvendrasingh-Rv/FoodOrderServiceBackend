package com.FoodOrderBackend.foodOrderBackend.service;

import com.FoodOrderBackend.foodOrderBackend.dto.OrderRequest;
import com.FoodOrderBackend.foodOrderBackend.dto.OrderResponse;
import com.FoodOrderBackend.foodOrderBackend.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    
    OrderResponse createOrder(OrderRequest request);
    
    Page<OrderResponse> getAllOrders(Pageable pageable);
    
    OrderResponse getOrderById(Long id);
    
    OrderResponse updateOrderStatus(Long id, OrderStatus status);
}
