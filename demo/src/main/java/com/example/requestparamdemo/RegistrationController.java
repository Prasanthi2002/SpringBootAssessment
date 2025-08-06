package com.example.requestparamdemo;

import org.springframework.web.bind.annotation.*;

@RestController
public class RegistrationController {

    @GetMapping("/register")
    public String register(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam String email,
        @RequestParam String birthday,
        @RequestParam String profession
    ) {
        return "<h2>✅ Registration Successful!</h2>" +
               "<p><strong>User Name:</strong> " + username + "</p>" +
               "<p><strong>Password:</strong> " + password + "</p>" +
               "<p><strong>Email:</strong> " + email + "</p>" +
               "<p><strong>Birthday:</strong> " + birthday + "</p>" +
               "<p><strong>Profession:</strong> " + profession + "</p>";
    }
}