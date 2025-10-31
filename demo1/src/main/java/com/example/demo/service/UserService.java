package com.example.demo.service;


import com.example.demo.dto.UserChangeLoginDto;
import com.example.demo.dto.UserLoginRequestDto;
import org.springframework.http.ResponseEntity;

public interface UserService {
    public boolean login(UserLoginRequestDto userLoginRequestDto);

    public boolean changePassword(UserChangeLoginDto changeLoginDto);



}
