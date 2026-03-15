package com.example.order.managment1.service;

import com.example.order.managment1.model.Order;
import com.example.order.managment1.model.OrderStatus;
import com.example.order.managment1.repository.OrderRepository;
import com.example.order.managment1.util.OrderLogger;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class OrderService {

    private OrderRepository repository = new OrderRepository();
    private OrderLogger logger = new OrderLogger();

    private ExecutorService executor = Executors.newFixedThreadPool(5);

    public void placeOrder(Order order) {

        if(order.getAmount() <= 0){
            throw new RuntimeException("Invalid order");
        }

        repository.addOrder(order);
        logger.logOrder(order);

        executor.submit(() -> processOrder(order));
    }

    private void processOrder(Order order) {

        try {

            order.setStatus(OrderStatus.PROCESSING);

            Thread.sleep(2000);

            order.setStatus(OrderStatus.COMPLETED);

        } catch(Exception e) {

            order.setStatus(OrderStatus.FAILED);
        }
    }
}
