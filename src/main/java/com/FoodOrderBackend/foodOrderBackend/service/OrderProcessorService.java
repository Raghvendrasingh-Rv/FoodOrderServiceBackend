package com.FoodOrderBackend.foodOrderBackend.service;

import com.FoodOrderBackend.foodOrderBackend.entity.Order;
import com.FoodOrderBackend.foodOrderBackend.entity.OrderStatus;
import com.FoodOrderBackend.foodOrderBackend.queue.OrderQueue;
import com.FoodOrderBackend.foodOrderBackend.repository.OrderRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessorService {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderProcessorService.class);
    
    private final OrderQueue orderQueue;
    private final OrderRepository orderRepository;
    
    public OrderProcessorService(OrderQueue orderQueue, OrderRepository orderRepository) {
        this.orderQueue = orderQueue;
        this.orderRepository = orderRepository;
    }
    
    @PostConstruct
    public void startProcessing() {
        startWorkerThread(1);
        startWorkerThread(2);
        logger.info("Order processing service started with 2 threads");
    }
    
    private void startWorkerThread(int threadId) {
        new Thread(() -> {
            logger.info("Order processor thread {} started", threadId);
            
            while (true) {
                try {
                    Long orderId = orderQueue.getNextOrder();
                    processOrder(orderId, threadId);
                } catch (InterruptedException e) {
                    logger.info("Order processor thread {} stopped", threadId);
                    break;
                } catch (Exception e) {
                    logger.error("Error in thread {}: {}", threadId, e.getMessage());
                }
            }
        }, "order-processor-" + threadId).start();
    }
    
    private void processOrder(Long orderId, int threadId) {
        try {
            logger.info("Thread {} processing order: {}", threadId, orderId);

            Order order = orderRepository.findById(orderId).orElse(null);
            if (order == null) {
                logger.warn("Order {} not found", orderId);
                return;
            }

            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);

            Thread.sleep(5000);

            order.setStatus(OrderStatus.PROCESSED);
            orderRepository.save(order);
            logger.info("Order {} processed successfully", orderId);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            logger.error("Failed to process order {}: {}", orderId, e.getMessage());
            try {
                orderRepository.findById(orderId).ifPresent(order -> {
                    order.setStatus(OrderStatus.PENDING);
                    orderRepository.save(order);
                });
            } catch (Exception ignored) {}
        }
    }
}
