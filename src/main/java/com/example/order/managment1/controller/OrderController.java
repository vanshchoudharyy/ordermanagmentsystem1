package com.example.order.managment1.controller;


import com.example.order.managment1.model.Order;
import com.example.order.managment1.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class   OrderController {

    private OrderService service = new OrderService();

    @PostMapping
    public String placeOrder(@RequestBody Order order) {

        Order Order = null;
        service.placeOrder(Order);

        return "Order placed successfully";
    }
}