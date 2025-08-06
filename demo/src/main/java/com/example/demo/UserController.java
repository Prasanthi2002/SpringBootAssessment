package com.example.demo;
import com.example.demo.User;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        // You could save the user to DB or process it
        return user; // Echoing back the received user
    }
}
