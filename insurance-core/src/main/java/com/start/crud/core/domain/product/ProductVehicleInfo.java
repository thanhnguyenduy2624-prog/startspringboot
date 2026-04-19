package com.start.crud.core.domain.product;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductVehicleInfo {
    private Long id;
    private Long productId;
    private String vehicleType; // CAR / BIKE
    private String engineCapacity;
    private LocalDateTime createdAt;
}
