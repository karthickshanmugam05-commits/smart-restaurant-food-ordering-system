
package com.restaurant.demo.restaurant.repository;

import com.restaurant.demo.restaurant.entity.RestaurantOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<RestaurantOrder, Long> {
}
