package com.agricultural.traceability;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.agricultural.traceability.mapper")
public class TraceabilityApplication {
    public static void main(String[] args) {
        SpringApplication.run(TraceabilityApplication.class, args);
    }
}