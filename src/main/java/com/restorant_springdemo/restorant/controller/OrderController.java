package com.restorant_springdemo.restorant.controller;

import com.restorant_springdemo.restorant.dto.OrderDto;
import com.restorant_springdemo.restorant.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    private OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {

        this.orderService = orderService;

    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    public OrderDto saveOrder(
            @Valid @RequestBody OrderDto orderDto) {

        return orderService.saveOrder(orderDto);

    }
}