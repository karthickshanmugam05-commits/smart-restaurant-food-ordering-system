package com.restaurant.demo.restaurant.repository;

import com.restaurant.demo.restaurant.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {
    
}