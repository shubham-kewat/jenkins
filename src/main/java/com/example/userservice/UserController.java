package com.example.userservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final List<User> users = List.of(
            new User(1L, "Shubham", "shubham@example.com"),
            new User(2L, "Rahul", "rahul@example.com"),
            new User(3L, "Amit", "amit@example.com")
    );

    @GetMapping
    public List<User> getUsers() {
        return users;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return users.stream()
                .filter(user -> user.id().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }
}