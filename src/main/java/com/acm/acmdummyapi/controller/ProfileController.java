package com.acm.acmdummyapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ProfileController {

    @GetMapping("/profile")
    public Map<String, Object> getProfile() {

        return Map.of(
                "name", "Misba",
                "status", "Active",
                "city", "Roorkee"
        );
    }
}