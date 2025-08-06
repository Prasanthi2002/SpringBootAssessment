package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ValueDemoApplication implements CommandLineRunner {

    @Autowired
    private ValueExample example;

    public static void main(String[] args) {
        SpringApplication.run(ValueDemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        example.printValues();
    }
}