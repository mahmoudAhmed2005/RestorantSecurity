package com.restorant_springdemo.restorant.controller;
import com.restorant_springdemo.restorant.dto.UserDto;
import com.restorant_springdemo.restorant.dto.SignupRequestDto;
import com.restorant_springdemo.restorant.dto.LoginRequestDto;
import com.restorant_springdemo.restorant.dto.LoginResponseDto;
import com.restorant_springdemo.restorant.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;

    }

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signUp(
            @Valid @RequestBody SignupRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.signUp(request));

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {

        return ResponseEntity.ok(
                authService.login(request));

    }
}