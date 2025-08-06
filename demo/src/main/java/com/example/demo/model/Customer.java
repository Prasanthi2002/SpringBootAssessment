package com.example.demo.model;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Customer {

    @NotBlank(message = "{customer.name.notblank}")
    private String name;

    @Email(message = "{customer.email.invalid}")
    @NotBlank(message = "{customer.email.notblank}")
    private String email;

    @Min(value = 18, message = "{customer.age.min}")
    @Max(value = 100, message = "{customer.age.max}")
    private int age;

    @NotBlank(message = "{customer.gender.notblank}")
    private String gender;

    @NotNull(message = "{customer.birthday.notnull}")
    private LocalDate birthday;

    @Pattern(regexp = "\\d{10}", message = "{customer.phone.invalid}")
    private String phone;

    // Getters and setters
}