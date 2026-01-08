package com.example.OpenEducation.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class DebugProperties {

    @Autowired
    private Environment env;

    @PostConstruct
    public void printJwtSecret() {
        System.out.println("Resolved jwt.secret = " + env.getProperty("jwt.secret"));
        System.out.println("hello");
        System.out.println("hello");
    }
}
