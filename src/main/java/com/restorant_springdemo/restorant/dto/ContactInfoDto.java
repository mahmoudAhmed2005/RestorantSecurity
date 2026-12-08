package com.restorant_springdemo.restorant.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContactInfoDto {

    private Long id;

    @NotBlank(message = "contact.name.required")
    @Size(min = 2, max = 100, message = "contact.name.size")
    private String name;

    @NotBlank(message = "contact.email.required")
    @Email(message = "contact.email.invalid")
    @Size(max = 255, message = "contact.email.size")
    private String email;

    @NotBlank(message = "contact.subject.required")
    @Size(min = 2, max = 255, message = "contact.subject.size")
    private String subject;

    @NotBlank(message = "contact.message.required")
    @Size(min = 2, max = 2000, message = "contact.message.size")
    private String message;

    private Long userId;

}