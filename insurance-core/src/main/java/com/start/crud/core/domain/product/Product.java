package com.start.crud.core.domain.product;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Product {
    private Long id;

    private String name;
    private String code;
    private String type; // LIFE / HEALTH / VEHICLE

    private String description;

    private BigDecimal basePrice;
    private BigDecimal minPremium;
    private BigDecimal maxPremium;

    private Integer ageMin;
    private Integer ageMax;
    private String gender;

    private BigDecimal coverageAmount;
    private Integer durationMonths;

    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // relation (MyBatis mapping)
    private List<ProductRider> riders;
    private ProductVehicleInfo vehicleInfo;
}
