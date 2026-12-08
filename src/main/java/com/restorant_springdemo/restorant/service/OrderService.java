package com.restorant_springdemo.restorant.service;

import com.restorant_springdemo.restorant.dto.OrderDto;

public interface OrderService {

    OrderDto saveOrder(OrderDto orderDto);

}