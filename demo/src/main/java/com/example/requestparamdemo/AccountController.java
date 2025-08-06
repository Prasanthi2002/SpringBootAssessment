package com.example.requestparamdemo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class AccountController {

    @GetMapping("/{id}/accounts")
    public String getAccounts(
            @PathVariable String id,
            @RequestParam String type,
            @RequestParam(required = false, defaultValue = "unknown") String status) {

        return "<h2>🔍 Account Lookup</h2>" +
               "<p><strong>User ID:</strong> " + id + "</p>" +
               "<p><strong>Account Type:</strong> " + type + "</p>" +
               "<p><strong>Status:</strong> " + status + "</p>";
    }
}