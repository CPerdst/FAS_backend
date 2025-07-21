package com.l1akr.fas_user.controller;

import com.l1akr.fas_user.properties.FasUserProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final FasUserProperties fasUserProperties;

    public UserController(FasUserProperties fasUserProperties) {
        this.fasUserProperties = fasUserProperties;
    }

    @GetMapping("/health")
    public String health() {
        return fasUserProperties.getHealthBeat();
    }

    @GetMapping("/user/:id")
    public String user(@RequestParam("id") String id) {
        return "";
    }

}
