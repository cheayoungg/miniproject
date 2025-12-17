package com.miniproject.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Testcontroller {
    @GetMapping("/test")
    public String getMethodName() {
        return "문자출력 컨트롤러 test";
    }    
}
