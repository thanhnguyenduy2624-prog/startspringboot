package com.start.crud.infra.persistence.products;

import com.start.crud.app.dto.products.RiderRequest;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RiderMapper {
    @Insert("""
        INSERT INTO product_rider(product_id, name, price)
        VALUES(#{productId}, #{r.name}, #{r.price})
    """)
    void insert(@Param("productId") Long productId,
                @Param("r") RiderRequest request);
}
