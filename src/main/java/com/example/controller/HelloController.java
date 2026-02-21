package com.example.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping
    public String getHelloWorld(@RequestHeader(value = "X-Correlation-Id", required = false) String correlationId) {
        if (correlationId == null || correlationId.trim().isEmpty()) {
            return "Error: 'X-Correlation-Id' header is mandatory";
        }
        
        String externalApiUrl = "http://localhost:12001/hello";
        
        try {
            // Create headers with X-Correlation-Id
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-Correlation-Id", correlationId);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            String response = restTemplate.getForObject(externalApiUrl, String.class);
            
            JsonNode jsonNode = objectMapper.readTree(response);
            String invocationUrl = jsonNode.get("invocationUrl").asText();
            
            // Check if it's a URL
            if (invocationUrl.startsWith("http://") || invocationUrl.startsWith("https://")) {
                return restTemplate.getForObject(invocationUrl, String.class);
            }
            
            // Check if it's a number between 100 and 501
            try {
                int number = Integer.parseInt(invocationUrl);
                if (number >= 100 && number <= 501) {
                    return String.valueOf(number);
                }
            } catch (NumberFormatException e) {
                // Not a number, return as text
            }
            
            return invocationUrl;
        } catch (Exception e) {
            return "Error parsing response: " + e.getMessage();
        }
    }
}
