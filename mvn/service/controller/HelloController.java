package com.devops.demo.controller;

import com.devops.demo.service.HelloService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {

        this.helloService = helloService;

    }

    @GetMapping("/")
    public String home() {

        return helloService.getMessage();

    }

    @GetMapping("/health")
    public String health() {

        return helloService.getHealth();

    }
}
