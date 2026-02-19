package com.example.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/sample")
    public ResponseEntity<String> sample() {
        return ResponseEntity.ok("sample");
    }
}
