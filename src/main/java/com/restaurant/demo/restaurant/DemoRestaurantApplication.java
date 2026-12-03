package com.restaurant.demo.restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.restaurant.demo.restaurant.repository")
public class DemoRestaurantApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoRestaurantApplication.class, args);
    }
}