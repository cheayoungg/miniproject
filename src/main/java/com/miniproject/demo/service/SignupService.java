package com.miniproject.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.miniproject.demo.domain.User;
import com.miniproject.demo.dto.SignupRequest;
import com.miniproject.demo.dto.SignupResponse;
import com.miniproject.demo.repository.SignupRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignupService {
    //request 받아서 response로 반환
    // 받은 request 이미 존재하는지 판단
    // 비밀번호 인코딩 후 저장
    //request -> 엔티티
    //엔티티 db저장
    //저장된 엔티티 -> response로 변환

    private final SignupRepository signupRepository;
    private final PasswordEncoder passwordEncoder;

    public SignupResponse register(SignupRequest request){
        if (signupRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("이미 존재하는 이메일");
        }

        String encodigPassword = passwordEncoder.encode(request.getPassword());

        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setPassword(encodigPassword);

        User saved = signupRepository.save(user);

        return SignupResponse.builder()
                .email(saved.getEmail())
                .name(saved.getName())
                .build();
    }

}
