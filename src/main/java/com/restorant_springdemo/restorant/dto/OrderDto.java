package com.restorant_springdemo.restorant.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDto {

    private Long id;

    private String code;

    @NotEmpty(message = "order.products.notEmpty")
    private List<@NotNull(message = "product.id.notNull")
    @Positive(message = "product.id.positive") Long> productIds;

    @NotNull(message = "order.totalPrice.notNull")
    @DecimalMin(value = "0.01", message = "order.totalPrice.invalid")
    private BigDecimal totalPrice;

    @NotNull(message = "order.totalNumber.notNull")
    @Min(value = 1, message = "order.totalNumber.invalid")
    private Integer totalNumber;

    private Long userId;

}