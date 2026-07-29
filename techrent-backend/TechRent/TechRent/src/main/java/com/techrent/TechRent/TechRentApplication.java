package com.techrent.TechRent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.techrent")
@EnableJpaRepositories(basePackages = "com.techrent.repository")
@EntityScan(basePackages = "com.techrent.entity")
public class TechRentApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechRentApplication.class, args);
    }
}