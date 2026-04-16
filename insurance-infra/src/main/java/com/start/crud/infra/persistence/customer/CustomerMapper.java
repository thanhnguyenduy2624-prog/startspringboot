package com.start.crud.infra.persistence.customer;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface CustomerMapper {

    Optional<CustomerEntity> findById(@Param("id") Long id);
    List<CustomerEntity> findAll();
    int countByIdentityNo(@Param("identityNo") String identityNo);
    void insert(CustomerEntity entity);
    void update(CustomerEntity entity);
    void deleteById(@Param("id") Long id);
}
