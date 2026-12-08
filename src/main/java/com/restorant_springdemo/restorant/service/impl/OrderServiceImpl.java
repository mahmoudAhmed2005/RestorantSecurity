package com.restorant_springdemo.restorant.service.impl;

import com.restorant_springdemo.restorant.dto.OrderDto;
import com.restorant_springdemo.restorant.exception.SystemException;
import com.restorant_springdemo.restorant.mapper.OrderMapper;
import com.restorant_springdemo.restorant.model.Order;
import com.restorant_springdemo.restorant.model.Product;
import com.restorant_springdemo.restorant.model.User;
import com.restorant_springdemo.restorant.repo.OrderRepo;
import com.restorant_springdemo.restorant.repo.ProductRepo;
import com.restorant_springdemo.restorant.repo.UserRepo;
import com.restorant_springdemo.restorant.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private OrderRepo orderRepo;
    private ProductRepo productRepo;
    private UserRepo userRepo;
    private OrderMapper orderMapper;

    @Autowired
    public OrderServiceImpl(OrderRepo orderRepo,
                            ProductRepo productRepo,
                            UserRepo userRepo,
                            OrderMapper orderMapper) {

        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.orderMapper = orderMapper;
    }

    @Override
    @Transactional
    public OrderDto saveOrder(OrderDto orderDto) {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {

            throw new AuthenticationCredentialsNotFoundException(
                    "Authentication required");
        }

        String username = authentication.getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() ->
                        new SystemException("user.notFound"));

        if (Objects.nonNull(orderDto.getId())) {

            throw new SystemException("order.id.mustBeNull");
        }

        if (Objects.isNull(orderDto.getProductIds())
                || orderDto.getProductIds().isEmpty()) {

            throw new SystemException("order.products.notEmpty");
        }

        List<Product> products = new ArrayList<>();

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Long productId : orderDto.getProductIds()) {

            if (Objects.isNull(productId)) {

                throw new SystemException("product.id.notNull");
            }

            if (productId <= 0) {

                throw new SystemException("product.id.positive");
            }

            Product product = productRepo.findById(productId)
                    .orElseThrow(() ->
                            new SystemException("product.notFound"));

            products.add(product);

            totalPrice = totalPrice.add(
                    BigDecimal.valueOf(product.getPrice())
            );
        }

        if (Objects.isNull(orderDto.getTotalNumber())
                || orderDto.getTotalNumber() != products.size()) {

            throw new SystemException("order.totalNumber.invalid");
        }

        if (Objects.isNull(orderDto.getTotalPrice())
                || orderDto.getTotalPrice().compareTo(totalPrice) != 0) {

            throw new SystemException("order.totalPrice.invalid");
        }

        Order order = orderMapper.toEntity(orderDto);

        order.setProducts(products);

        order.setTotalPrice(totalPrice);

        order.setTotalNumber(products.size());

        order.setCode(generateOrderCode());

        order.setUser(user);

        Order savedOrder = orderRepo.save(order);

        return orderMapper.toDto(savedOrder);
    }

    private String generateOrderCode() {

        String code = "ORD-" + UUID.randomUUID().toString();

        while (orderRepo.existsByCode(code)) {

            code = "ORD-" + UUID.randomUUID().toString();
        }

        return code;
    }
}