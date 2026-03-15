package com.example.order.managment1.openfeign;

import com.example.order.managment1.model.Order;

import java.util.List;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/orders")
    List<Order> getOrders();
}
