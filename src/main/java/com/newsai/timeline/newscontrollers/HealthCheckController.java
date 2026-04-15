package com.newsai.timeline.newcontrollers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthCheckController {

    @GetMapping("/health")
    Map<String,Object> getHealthStatus(){

        // We use a Map because Spring automatically converts it to a JSON object
        Map<String,Object> response = new LinkedHashMap<>();
        response.put("status","up");
        response.put("timestamp", LocalDateTime.now());
        response.put("message","Your app is up");

        return response;

    }
}
