package com.start.crud.infra.persistence.products;

import com.start.crud.app.dto.products.ProductRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface VehicleMapper {
    @Insert("""
        INSERT INTO product_vehicle_info(
            product_id, vehicle_type, engine_capacity
        )
        VALUES(
            #{productId},
            #{req.vehicleType},
            #{req.engineCapacity}
        )
    """)
    void insert(@Param("productId") Long productId,
                @Param("req") ProductRequest request);
}
