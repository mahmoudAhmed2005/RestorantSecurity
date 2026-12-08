package com.restorant_springdemo.restorant.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class SignupRequestDto {

    @NotBlank(message = "not_empty.username")
    @Size(min = 7, message = "size.username")
    private String username;

    @NotBlank(message = "not_empty.password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d\\s])\\S{7,}$",
            message = "error.password"
    )
    private String password;

    @NotNull(message = "not_empty.user_details")
    @Valid
    private UserDetailsDto userDetails;
}
