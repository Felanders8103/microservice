package ru.netology;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        return new User(userId, "Ivanov Ivan", "Moscow, Tverskaya 1",
                "+79991234567", "ivan@mail.ru");
    }
}
