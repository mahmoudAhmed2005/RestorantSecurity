package com.restorant_springdemo.restorant.security;

import com.restorant_springdemo.restorant.repo.UserRepo;
import org.hibernate.Hibernate;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.restorant_springdemo.restorant.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepo userRepo;

    public CustomUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> result = userRepo.findByUsername(username);

        if (result.isEmpty()) {

            throw new UsernameNotFoundException("Invalid credentials");
        }
        User user = result.get();

        Hibernate.initialize(user.getRoles());

        return new CustomUserDetails(user);
    }
}