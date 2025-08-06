package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ValueExample {

    @Value("${app.example.integer-value:100}")
    private int intValue;

    @Value("${app.example.decimal-value:99.99}")
    private double decimalValue;

    @Value("${app.example.boolean-value:true}")
    private boolean boolValue;

    @PostConstruct
    public void printValues() {
        System.out.println("Integer Value: " + intValue);
        System.out.println("Decimal Value: " + decimalValue);
        System.out.println("Boolean Value: " + boolValue);
    }

    public int getIntValue() {
        return intValue;
    }

    public double getDecimalValue() {
        return decimalValue;
    }

    public boolean isBoolValue() {
        return boolValue;
    }
}