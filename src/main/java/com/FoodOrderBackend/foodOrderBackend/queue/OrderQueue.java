package com.FoodOrderBackend.foodOrderBackend.queue;

import org.springframework.stereotype.Service;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class OrderQueue {
    
    private final BlockingQueue<Long> queue = new LinkedBlockingQueue<>();
    
    public void addOrder(Long orderId) {
        queue.offer(orderId);
    }
    
    public Long getNextOrder() throws InterruptedException {
        return queue.take();
    }
    
    public int getQueueSize() {
        return queue.size();
    }
}
