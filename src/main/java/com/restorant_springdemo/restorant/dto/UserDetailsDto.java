package com.restorant_springdemo.restorant.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsDto {


    @NotNull(message = "not_empty.age")
    @Min(value = 16, message = "error.age")
    @Max(value = 80, message = "error.age")
    private Integer age;

    @NotBlank(message = "not_empty.phone_number")
    private String phoneNumber;

    @NotBlank(message = "not_empty.address")
    private String address;

}
