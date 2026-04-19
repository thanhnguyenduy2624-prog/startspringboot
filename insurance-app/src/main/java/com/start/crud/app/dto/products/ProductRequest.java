package com.start.crud.app.dto.products;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductRequest {
    private Long generatedId;
    private String name;
    private String code;
    private String type;
    private String description;

    private BigDecimal basePrice;
    private BigDecimal minPremium;
    private BigDecimal maxPremium;

    private Integer ageMin;
    private Integer ageMax;
    private String gender;

    private BigDecimal coverageAmount;
    private Integer duration;

    private String status;

    // LIST riders (OK giữ nguyên)
    private List<RiderRequest> riders;

    // 🔥 FIX: FLAT fields (match form directly)
    private String vehicleType;
    private String engineCapacity;
}