package com.start.crud.infra.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(basePackages = "com.start.crud.infra.persistence")
public class MyBatisConfig {
}
