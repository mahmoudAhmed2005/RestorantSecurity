package com.restorant_springdemo.restorant.service.impl;

import com.restorant_springdemo.restorant.dto.UserDto;
import com.restorant_springdemo.restorant.dto.UserDetailsDto;
import com.restorant_springdemo.restorant.dto.RoleDto;
import com.restorant_springdemo.restorant.dto.SignupRequestDto;
import com.restorant_springdemo.restorant.dto.LoginRequestDto;
import com.restorant_springdemo.restorant.dto.LoginResponseDto;


import com.restorant_springdemo.restorant.exception.SystemException;
import com.restorant_springdemo.restorant.model.User;
import com.restorant_springdemo.restorant.model.UserDetails;
import com.restorant_springdemo.restorant.model.Role;
import com.restorant_springdemo.restorant.model.enams.RoleCode;

import com.restorant_springdemo.restorant.repo.UserRepo;
import com.restorant_springdemo.restorant.repo.RoleRepo;
import com.restorant_springdemo.restorant.repo.UserDetailsRepo;

import com.restorant_springdemo.restorant.security.TokenHandler;
import com.restorant_springdemo.restorant.service.AuthService;

import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Service
public class AuthServiceImpl  implements AuthService {


    private UserRepo userRepo;

    private RoleRepo roleRepo;

    private UserDetailsRepo userDetailsRepo;

    private PasswordEncoder passwordEncoder;

    private AuthenticationManager authenticationManager;

    private TokenHandler tokenHandler;

    public AuthServiceImpl(
            UserRepo userRepo,
            RoleRepo roleRepo,
            UserDetailsRepo userDetailsRepo,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            TokenHandler tokenHandler) {

        this.userRepo = userRepo;

        this.roleRepo = roleRepo;

        this.userDetailsRepo = userDetailsRepo;

        this.passwordEncoder = passwordEncoder;

        this.authenticationManager = authenticationManager;

        this.tokenHandler = tokenHandler;

    }

    @Override
    @Transactional
    public UserDto signUp(SignupRequestDto signupRequestDto) {

        if (userRepo.existsByUsername(
                signupRequestDto.getUsername())) {

            throw new SystemException(
                    "error.username.exists");
        }

        Role role = roleRepo.findByCode(RoleCode.USER)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "not_found.role"));

        User user = new User();

        user.setUsername(signupRequestDto.getUsername());

        user.setPassword(
                passwordEncoder.encode(
                        signupRequestDto.getPassword()));

        user.setEnabled(true);

        Set<Role> roles = new HashSet<>();

        roles.add(role);

        user.setRoles(roles);

        UserDetailsDto detailsDto =
                signupRequestDto.getUserDetails();

        UserDetails userDetails = new UserDetails();

        userDetails.setAge(detailsDto.getAge());

        userDetails.setPhoneNumber(
                detailsDto.getPhoneNumber());

        userDetails.setAddress(
                detailsDto.getAddress());

        user = userRepo.save(user);

        userDetails.setUser(user);

        userDetails = userDetailsRepo.save(userDetails);

        user.setUserDetails(userDetails);

        return convertToUserDto(user);

    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDto login(
            LoginRequestDto loginRequestDto) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequestDto.getUsername(),
                                loginRequestDto.getPassword()
                        )
                );

        User user = userRepo.findByUsername(
                        authentication.getName())
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "error.invalid.credentials"));

        String token = tokenHandler.generateToken(
                user.getUsername());

        List<String> userRoles = new ArrayList<>();

        for (Role role : user.getRoles()) {

            userRoles.add(role.getCode().name());

        }

        LoginResponseDto response = new LoginResponseDto();

        response.setId(user.getId());

        response.setUsername(user.getUsername());

        response.setToken(token);

        response.setUserRoles(userRoles);

        return response;

    }

    private UserDto convertToUserDto(User user) {

        UserDto userDto = new UserDto();

        userDto.setId(user.getId());

        userDto.setUsername(user.getUsername());

        userDto.setEnabled(user.getEnabled());

        Set<RoleDto> roleDtos = new HashSet<>();

        for (Role role : user.getRoles()) {

            RoleDto roleDto = new RoleDto();

            roleDto.setId(role.getId());

            roleDto.setCode(role.getCode());

            roleDtos.add(roleDto);

        }

        userDto.setRoles(roleDtos);

        if (user.getUserDetails() != null) {

            UserDetailsDto detailsDto = new UserDetailsDto();

            detailsDto.setAge(
                    user.getUserDetails().getAge());

            detailsDto.setPhoneNumber(
                    user.getUserDetails().getPhoneNumber());

            detailsDto.setAddress(
                    user.getUserDetails().getAddress());

            userDto.setUserDetails(detailsDto);

        }

        return userDto;

    }
}
