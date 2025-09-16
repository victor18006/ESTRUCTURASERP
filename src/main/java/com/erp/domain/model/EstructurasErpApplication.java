package com.estructuras.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class EstructurasErpApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(EstructurasErpApplication.class, args);
    }
}