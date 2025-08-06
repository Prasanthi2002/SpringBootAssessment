package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ClassKLM {

    @Autowired
    @Qualifier("classABC") // try changing to "classXYZ" to switch implementation
    private InterfacePQR pqr;

    public void showMessage() {
        pqr.display();
    }
}