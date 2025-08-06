package com.example.demo.controller;

import jakarta.validation.constraints.*;
import java.util.List;

public class FormController {

    @Size(min = 3, max = 30, message = "{student.firstname.size}")
    private String firstName;

    @Size(min = 3, max = 30, message = "{student.lastname.size}")
    private String lastName;

    @NotBlank(message = "{student.gender.required}")
    private String gender;

    @NotBlank(message = "{student.dob.required}")
    private String dob;

    @Email(message = "{student.email.invalid}")
    private String email;

    @NotBlank(message = "{student.section.required}")
    private String section;

    @NotBlank(message = "{student.country.required}")
    private String country;

    private boolean firstAttempt;

    @NotEmpty(message = "{student.subject.required}")
    private List<String> subjects;

    // Getters and Setters
}
