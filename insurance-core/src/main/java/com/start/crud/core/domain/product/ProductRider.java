package com.start.crud.core.domain.product;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductRider {
    private Long id;
    private Long productId;
    private String name;
    private BigDecimal price;
    private LocalDateTime createdAt;
}
