package com.FoodOrderBackend.foodOrderBackend.repository;

import com.FoodOrderBackend.foodOrderBackend.entity.Order;
import com.FoodOrderBackend.foodOrderBackend.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    Page<Order> findByCustomerNameContainingIgnoreCase(String customerName, Pageable pageable);
    
    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
}
