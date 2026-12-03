package com.restaurant.demo.restaurant.controller;

import com.restaurant.demo.restaurant.entity.RestaurantOrder;
import com.restaurant.demo.restaurant.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public List<RestaurantOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    @PostMapping
    public RestaurantOrder placeOrder(@RequestBody RestaurantOrder order) {
        return orderRepository.save(order);
    }

    @PatchMapping("/{id}/status")
    public RestaurantOrder updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        RestaurantOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return orderRepository.save(order);
    }
}