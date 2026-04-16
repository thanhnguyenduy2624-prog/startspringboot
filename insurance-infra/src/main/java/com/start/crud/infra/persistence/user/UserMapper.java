package com.start.crud.infra.persistence.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {

    Optional<UserEntity> findById(@Param("id") Long id);
    Optional<UserEntity> findByUsername(@Param("username") String username);
    List<UserEntity> findAll();
    int countByUsername(@Param("username") String username);
    void insert(UserEntity entity);
    void update(UserEntity entity);
    void deleteById(@Param("id") Long id);
}
