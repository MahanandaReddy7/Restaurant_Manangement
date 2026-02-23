package com.telangana.kitchen.controller;

import com.telangana.kitchen.model.Order;
import com.telangana.kitchen.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public String saveOrder(@RequestBody Map<String, Object> data) {
        try {
            Order order = new Order();
            order.setTableNumber(Integer.parseInt(data.get("tableNumber").toString()));
            order.setTotalAmount(Double.parseDouble(data.get("totalAmount").toString()));

            orderRepository.save(order);
            return "Order Saved!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}