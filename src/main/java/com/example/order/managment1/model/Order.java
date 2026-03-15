package com.example.order.managment1.model;

public class Order {

    private String orderId;
    private String customer;
    private OrderType type;
    private double amount;
    private OrderStatus status;

    public Order(String orderId, String customer, OrderType type, double amount) {
        this.orderId = orderId;
        this.customer = customer;
        this.type = type;
        this.amount = amount;
        this.status = OrderStatus.NEW;
    }

    public String getCustomer() { return customer; }
    public OrderType getType() { return type; }
    public double getAmount() { return amount; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
