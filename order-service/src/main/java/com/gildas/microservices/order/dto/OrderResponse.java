package com.gildas.microservices.order.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderResponse
{
    private long id;
    private String orderNumber;
    private BigDecimal price;
    private String skuCode;
    private Integer quantity;
}
