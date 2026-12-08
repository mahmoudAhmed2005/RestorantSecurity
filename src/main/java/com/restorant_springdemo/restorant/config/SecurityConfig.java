package com.restorant_springdemo.restorant.config;

import com.restorant_springdemo.restorant.security.AuthFilter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private AuthFilter authFilter;

    public SecurityConfig(AuthFilter authFilter) {
        this.authFilter = authFilter;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);

        http.cors(cors ->
                cors.configurationSource(corsConfigurationSource()));

        http.sessionManagement(session ->
                session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS));

        http.authorizeHttpRequests(auth -> auth

                .requestMatchers(HttpMethod.POST,
                        "/auth/login",
                        "/auth/signup").permitAll()

                .anyRequest().authenticated()
        );

        http.formLogin(AbstractHttpConfigurer::disable);

        http.httpBasic(AbstractHttpConfigurer::disable);

        http.exceptionHandling(exception -> exception

                .authenticationEntryPoint(
                        (request, response, e) ->
                                response.setStatus(401))

                .accessDeniedHandler(
                        (request, response, e) ->
                                response.setStatus(403))
        );

        http.addFilterBefore(
                authFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();

    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
                Arrays.asList("http://localhost:4200"));

        configuration.setAllowedMethods(
                Arrays.asList("GET", "POST", "PUT",
                        "DELETE", "PATCH", "OPTIONS"));

        configuration.setAllowedHeaders(
                Arrays.asList("Authorization",
                        "Content-Type", "Accept-Language"));

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;

    }

    @Bean
    public FilterRegistrationBean<AuthFilter> authFilterRegistration() {

        FilterRegistrationBean<AuthFilter> registration =
                new FilterRegistrationBean<>(authFilter);

        registration.setEnabled(false);

        return registration;

    }



}
