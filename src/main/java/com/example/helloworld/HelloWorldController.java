package com.example.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World";
    }
    
    @GetMapping("/api/public/login")
    public String login() {
        return "Please login with username 'test' and password '123456'";
    }
}