package com.l1Akr.gateway.controller;

import com.l1Akr.gateway.properties.GatewayProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class HealthController {

    private GatewayProperties properties;

    public HealthController(GatewayProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/health")
    public String health() {
        return properties.getHealthBeat();
    }

}
