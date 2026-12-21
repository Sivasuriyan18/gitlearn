package com.devops.demo.controller;

import com.devops.demo.service.HelloService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HelloService helloService;

    @Test
    void testHomeEndpoint() throws Exception {

        when(helloService.getMessage())
            .thenReturn("Hello! Spring Boot application is running successfully.");

        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(content().string(
                "Hello! Spring Boot application is running successfully."
            ));
    }

    @Test
    void testHealthEndpoint() throws Exception {

        when(helloService.getHealth())
            .thenReturn("Application Status: UP");

        mockMvc.perform(get("/health"))
            .andExpect(status().isOk())
            .andExpect(content().string("Application Status: UP"));
    }
}
