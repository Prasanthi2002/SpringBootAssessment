package com.example.requestparamdemo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedirectController {

    @GetMapping("/test")
    public String redirectToTest2() {
        // Will trigger HTTP 302 Found and redirect to /test2
        return "redirect:/test2";
    }

    @GetMapping("/test2")
    public String showTest2Page() {
        return "test2"; // This resolves to test2.html inside templates
    }
}