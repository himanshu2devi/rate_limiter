package com.example.ratelimiter.controller;

import com.example.ratelimiter.service.RateLimitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ProxyController {

    @Autowired
    private RateLimitService rateLimitService;

    private final RestTemplate restTemplate = new RestTemplate();
    private final String KONG_URL = "http://kong:8000";

    @GetMapping("/proxy/**")
    public ResponseEntity<String> proxy(HttpServletRequest request) {
        String ip = request.getRemoteAddr();

        if (!rateLimitService.allowRequest(ip)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded! Try later.");
        }

        String path = request.getRequestURI().replace("/proxy", "");
        String url = KONG_URL + path;

        try {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return response;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("Error forwarding request to Kong: " + e.getMessage());
        }
    }



    @PostMapping("/proxy/**")
    public ResponseEntity<String> proxyPost(HttpServletRequest request, @RequestBody(required = false) String body) {
        String ip = request.getRemoteAddr();

        if (!rateLimitService.allowRequest(ip)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded! Try later.");
        }

        String path = request.getRequestURI().replace("/proxy", "");
        String url = KONG_URL + path;

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(body, headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            return response;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("Error forwarding request to Kong: " + e.getMessage());
        }
    }
}
