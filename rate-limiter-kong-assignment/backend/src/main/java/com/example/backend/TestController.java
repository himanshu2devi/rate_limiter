package com.example.backend;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello from backend via Kong!";
    }

    @PostMapping("/hello")
    public String helloPost(@RequestBody String body) {
        return "Received payload of length: " + body.length();
    }
}
