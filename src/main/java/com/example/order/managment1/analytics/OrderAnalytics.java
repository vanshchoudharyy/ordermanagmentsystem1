package com.example.order.managment1.analytics;


import com.example.order.managment1.model.Order;
import com.example.order.managment1.model.OrderStatus;
import com.example.order.managment1.model.OrderType;
import com.example.order.managment1.repository.OrderRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderAnalytics {

    private OrderRepository repository;

    public OrderAnalytics(OrderRepository repository) {
        this.repository = repository;
    }

    public double totalOrderAmount() {

        return repository.getAllOrders()
                .stream()
                .mapToDouble(Order::getAmount)
                .sum();
    }

    public Map<OrderType, Long> countBuySell() {

        return repository.getAllOrders()
                .stream()
                .collect(Collectors.groupingBy(
                        Order::getType,
                        Collectors.counting()
                ));
    }

    public String topCustomer() {

        return repository.getAllOrders()
                .stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomer,
                        Collectors.summingDouble(Order::getAmount)
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    public Map<OrderStatus, List<Order>> groupByStatus() {

        return repository.getAllOrders()
                .stream()
                .collect(Collectors.groupingBy(Order::getStatus));
    }
}
