package com.start.crud.infra.persistence.products;

import com.start.crud.app.dto.products.ProductRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface ProductMapper {
    @Insert("""
        INSERT INTO products(
            name, code, type, description,
            base_price, min_premium, max_premium,
            age_min, age_max, gender,
            coverage_amount, duration_months, status
        )
        VALUES (
            #{name}, #{code}, #{type}, #{description},
            #{basePrice}, #{minPremium}, #{maxPremium},
            #{ageMin}, #{ageMax}, #{gender},
            #{coverageAmount}, #{duration}, #{status}
        )
    """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(ProductRequest req);
}
