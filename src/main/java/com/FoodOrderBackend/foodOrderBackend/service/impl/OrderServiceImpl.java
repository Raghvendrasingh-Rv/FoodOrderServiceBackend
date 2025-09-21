package com.FoodOrderBackend.foodOrderBackend.service.impl;

import com.FoodOrderBackend.foodOrderBackend.dto.OrderRequest;
import com.FoodOrderBackend.foodOrderBackend.dto.OrderResponse;
import com.FoodOrderBackend.foodOrderBackend.entity.Order;
import com.FoodOrderBackend.foodOrderBackend.entity.OrderStatus;
import com.FoodOrderBackend.foodOrderBackend.exception.OrderNotFoundException;
import com.FoodOrderBackend.foodOrderBackend.queue.OrderQueue;
import com.FoodOrderBackend.foodOrderBackend.repository.OrderRepository;
import com.FoodOrderBackend.foodOrderBackend.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {
    
    private final OrderRepository orderRepository;
    private final OrderQueue orderQueue;
    
    public OrderServiceImpl(OrderRepository orderRepository, OrderQueue orderQueue) {
        this.orderRepository = orderRepository;
        this.orderQueue = orderQueue;
    }
    
    @Override
    public OrderResponse createOrder(OrderRequest request) {
        Order order = new Order(request.getCustomerName(), request.getItems(), request.getTotalAmount());
        Order savedOrder = orderRepository.save(order);

        orderQueue.addOrder(savedOrder.getId());

        return toResponse(savedOrder);
    }
    
    @Override
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable).map(this::toResponse);
    }
    
    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new OrderNotFoundException(id));
        return toResponse(order);
    }
    
    @Override
    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new OrderNotFoundException(id));
        order.setStatus(status);
        Order updatedOrder = orderRepository.save(order);
        return toResponse(updatedOrder);
    }
    
    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
            order.getId(),
            order.getCustomerName(),
            order.getItems(),
            order.getTotalAmount(),
            order.getOrderTime(),
            order.getStatus()
        );
    }
}
