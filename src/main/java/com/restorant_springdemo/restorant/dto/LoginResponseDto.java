package com.restorant_springdemo.restorant.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class LoginResponseDto {


    private Long id;

    private String username;

    private String token;

    private List<String> userRoles;
}
