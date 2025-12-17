package com.miniproject.demo.dto;

import lombok.Getter;
import lombok.Setter;

// 회원정보 받음
@Getter
@Setter
public class SignupRequest {
    private String name;
    private String email;
    private String password;
    private String checkpassword;
    private String phone;
}
