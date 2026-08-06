package com.example.oAuth2.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class OAuth2Controller {

    @GetMapping("/hi")
    public String hi() {
        return "Hi there!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello there!";
    }

    @GetMapping("/me")
    public Map<String, Object> getUser(@AuthenticationPrincipal OAuth2User user) {
        Map<String, Object> map = new HashMap<>();

        map.put("name", user.getName());
        map.put("email", user.getAttribute("email"));
        return map;
    }
}
