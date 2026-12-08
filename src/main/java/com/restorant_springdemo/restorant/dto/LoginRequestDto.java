package com.restorant_springdemo.restorant.dto;


import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class LoginRequestDto {

    @NotBlank(message = "not_empty.username")
    private String username;

    @NotBlank(message = "not_empty.password")
    private String password;
}
