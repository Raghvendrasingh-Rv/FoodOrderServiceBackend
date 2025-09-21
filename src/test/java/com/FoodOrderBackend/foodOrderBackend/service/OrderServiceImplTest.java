package com.FoodOrderBackend.foodOrderBackend.service;

import com.FoodOrderBackend.foodOrderBackend.dto.OrderRequest;
import com.FoodOrderBackend.foodOrderBackend.dto.OrderResponse;
import com.FoodOrderBackend.foodOrderBackend.entity.Order;
import com.FoodOrderBackend.foodOrderBackend.entity.OrderStatus;
import com.FoodOrderBackend.foodOrderBackend.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Transactional
class OrderServiceImplTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    private OrderRequest testOrderRequest;

    @BeforeEach
    void setUp() {
        orderRepository.deleteAll();
        testOrderRequest = new OrderRequest();
        testOrderRequest.setCustomerName("John Doe");
        testOrderRequest.setItems("[{\"name\":\"Pizza\",\"quantity\":2,\"price\":25.50}]");
        testOrderRequest.setTotalAmount(new BigDecimal("51.00"));
    }

    @Test
    void testCreateOrder() {
        OrderResponse result = orderService.createOrder(testOrderRequest);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("John Doe", result.getCustomerName());
        assertEquals(new BigDecimal("51.00"), result.getTotalAmount());
        assertEquals(OrderStatus.PENDING, result.getStatus());
    }

    @Test
    void testGetOrderById() {
        OrderResponse createdOrder = orderService.createOrder(testOrderRequest);
        
        OrderResponse result = orderService.getOrderById(createdOrder.getId());
        
        assertNotNull(result);
        assertEquals("John Doe", result.getCustomerName());
    }

    @Test
    void testGetOrderByIdNotFound() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void testGetAllOrders() {
        orderService.createOrder(testOrderRequest);
        
        OrderRequest secondRequest = new OrderRequest();
        secondRequest.setCustomerName("Jane Smith");
        secondRequest.setItems("[{\"name\":\"Burger\",\"quantity\":1,\"price\":15.00}]");
        secondRequest.setTotalAmount(new BigDecimal("15.00"));
        orderService.createOrder(secondRequest);

        Page<OrderResponse> result = orderService.getAllOrders(PageRequest.of(0, 10));

        assertEquals(2, result.getTotalElements());
        assertEquals("John Doe", result.getContent().get(0).getCustomerName());
        assertEquals("Jane Smith", result.getContent().get(1).getCustomerName());
    }

    @Test
    void testUpdateOrderStatus() {
        OrderResponse createdOrder = orderService.createOrder(testOrderRequest);

        OrderResponse result = orderService.updateOrderStatus(createdOrder.getId(), OrderStatus.PROCESSING);

        assertEquals(OrderStatus.PROCESSING, result.getStatus());

        Order updatedOrder = orderRepository.findById(createdOrder.getId()).orElse(null);
        assertNotNull(updatedOrder);
        assertEquals(OrderStatus.PROCESSING, updatedOrder.getStatus());
    }

    @Test
    void testUpdateOrderStatusNotFound() {
        assertThrows(RuntimeException.class, () -> 
            orderService.updateOrderStatus(999L, OrderStatus.PROCESSED));
    }
}
