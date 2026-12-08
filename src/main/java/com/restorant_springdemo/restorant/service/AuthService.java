package com.restorant_springdemo.restorant.service;

import com.restorant_springdemo.restorant.dto.LoginRequestDto;
import com.restorant_springdemo.restorant.dto.LoginResponseDto;
import com.restorant_springdemo.restorant.dto.SignupRequestDto;
import com.restorant_springdemo.restorant.dto.UserDto;

public interface AuthService {

    UserDto signUp(SignupRequestDto signupRequestDto);

    LoginResponseDto login(LoginRequestDto loginRequestDto);
}
