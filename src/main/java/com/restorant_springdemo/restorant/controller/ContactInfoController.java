package com.restorant_springdemo.restorant.controller;

import com.restorant_springdemo.restorant.dto.ContactInfoDto;
import com.restorant_springdemo.restorant.service.ContactInfoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contacts")
public class ContactInfoController {

    private ContactInfoService contactInfoService;

    @Autowired
    public ContactInfoController(
            ContactInfoService contactInfoService) {

        this.contactInfoService = contactInfoService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    public ContactInfoDto saveContactInfo(
            @Valid @RequestBody ContactInfoDto contactInfoDto) {

        return contactInfoService.saveContactInfo(contactInfoDto);
    }
}