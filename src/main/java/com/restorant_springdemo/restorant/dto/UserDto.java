package com.restorant_springdemo.restorant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {


    private Long id;

    private String username;

    private Boolean enabled;

    private Set<RoleDto> roles;

    private UserDetailsDto userDetails;
}
