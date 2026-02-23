package com.telangana.kitchen.controller;

import com.telangana.kitchen.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*") 
public class ReportController {

    private final OrderRepository orderRepository;

    public ReportController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/today-sales")
    public Map<String, Double> getTodaySales() {
        Double sales = orderRepository.getTodaySales();
        // Return 0.0 if no sales have been made today yet
        return Collections.singletonMap("amount", sales != null ? sales : 0.0);
    }
}