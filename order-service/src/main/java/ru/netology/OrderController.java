package ru.netology;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @GetMapping("/by-user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId) {
        return List.of(
                new Order(1L, userId, 1500.0, "RUB", List.of("Книга", "Ручка")),
                new Order(2L, userId, 300.0, "RUB", List.of("Носки"))
        );
    }
}
