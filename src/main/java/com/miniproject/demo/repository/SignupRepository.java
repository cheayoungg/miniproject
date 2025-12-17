package com.miniproject.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miniproject.demo.domain.User;

public interface SignupRepository extends JpaRepository<User, Long>{
    boolean existsByEmail(String email);

}
