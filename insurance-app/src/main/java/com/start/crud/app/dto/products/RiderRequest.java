package com.start.crud.app.dto.products;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RiderRequest {
    private String name;
    private BigDecimal price;
}
