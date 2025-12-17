package com.miniproject.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.miniproject.demo.dto.SignupRequest;
import com.miniproject.demo.dto.SignupResponse;
import com.miniproject.demo.service.SignupService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class SignupController {
    private final SignupService signupService;

    @PostMapping("/signup")
    public SignupResponse postMethodName(@RequestBody SignupRequest request) {
        
        return signupService.register(request);
    }
    

}
