package com.example.demo.service;

import com.example.demo.dto.UserChangeLoginDto;
import com.example.demo.dto.UserLoginRequestDto;
import com.example.demo.entities.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean login(UserLoginRequestDto userLoginRequestDto) {
        Optional<User> user = userRepository.findByUsername(userLoginRequestDto.getUsername());
        if(userRepository.findByUsername(userLoginRequestDto.getUsername()).isPresent()){

            if(userLoginRequestDto.getPassword().equals(user.get().getPassword())){
                return true;
            }
            else{
                return false;
            }

        }
        else {
            throw new IllegalArgumentException("no such user");
        }
    }

    @Override
    public boolean changePassword(UserChangeLoginDto changeLoginDto) {


        if(userRepository.findByUsername(changeLoginDto.getUsername()).isPresent()){
            Optional<User> user = userRepository.findByUsername(changeLoginDto.getUsername());

            if(user.get().getPassword().equals(changeLoginDto.getOldPassword())){
                user.get().setPassword(changeLoginDto.getNewPassword());

                userRepository.save(user.get());
                return true;
            }
            else {
                return false;
            }

        }

        else {
            throw new IllegalArgumentException("no such user");
        }


    }
}
