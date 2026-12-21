package com.devops.demo.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getMessage() {

        return "Hello! Spring Boot application is running successfully.";

    }

    public String getHealth() {

        return "Application Status: UP";

    }
}
