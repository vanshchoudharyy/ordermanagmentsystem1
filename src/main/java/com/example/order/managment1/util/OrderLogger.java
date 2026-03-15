package com.example.order.managment1.util;

import com.example.order.managment1.model.Order;

import java.io.IOException;
import java.io.*;
public class OrderLogger {

    public void logOrder(Order order) {

        try(FileWriter writer = new FileWriter("orders.log", true)) {

            writer.write(order.getCustomer() + " "
                    + order.getType() + " "
                    + order.getAmount() + "\n");

        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
