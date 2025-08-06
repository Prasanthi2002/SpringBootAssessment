package com.example.demo.controller;

import com.example.demo.model.Customer;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customer")

public class CustomerController {

  @GetMapping("/form")
  public String showForm(Model model) {
    model.addAttribute("customer", new Customer());
    return "customerForm";
  }

  @PostMapping("/processForm")
  public String saveCustomer(@Valid @ModelAttribute("customer") Customer customer,
                             BindingResult result,
                             Model model) {
    if (result.hasErrors()) {
      return "customerForm";
    }
    model.addAttribute("customer", "customer ");
    return "success";
  }
}