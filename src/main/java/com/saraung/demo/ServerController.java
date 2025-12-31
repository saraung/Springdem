package com.saraung.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServerController {
    @RequestMapping("/health")
    public HealthResponse health(){
        return new HealthResponse("Server is alive");
    }
}
