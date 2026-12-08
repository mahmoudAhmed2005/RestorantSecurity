package com.restorant_springdemo.restorant.service.impl;

import com.restorant_springdemo.restorant.dto.ContactInfoDto;
import com.restorant_springdemo.restorant.mapper.ContactInfoMapper;
import com.restorant_springdemo.restorant.model.ContactInfo;
import com.restorant_springdemo.restorant.model.User;
import com.restorant_springdemo.restorant.repo.ContactInfoRepo;
import com.restorant_springdemo.restorant.repo.UserRepo;
import com.restorant_springdemo.restorant.service.ContactInfoService;
import com.restorant_springdemo.restorant.exception.SystemException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {

    private ContactInfoMapper contactInfoMapper;

    private ContactInfoRepo contactInfoRepo;

    private UserRepo userRepo;

    @Autowired
    public ContactInfoServiceImpl(
            ContactInfoMapper contactInfoMapper,
            ContactInfoRepo contactInfoRepo,
            UserRepo userRepo) {

        this.contactInfoMapper = contactInfoMapper;
        this.contactInfoRepo = contactInfoRepo;
        this.userRepo = userRepo;
    }

    @Override
    @Transactional
    public ContactInfoDto saveContactInfo(
            ContactInfoDto contactInfoDto) {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {

            throw new AuthenticationCredentialsNotFoundException(
                    "Authentication required");
        }

        String username = authentication.getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() ->
                        new SystemException("user.notFound"));

        if (Objects.nonNull(contactInfoDto.getId())) {

            throw new SystemException("contact.id.mustBeNull");
        }

        ContactInfo contactInfo =
                contactInfoMapper.toEntity(contactInfoDto);

        contactInfo.setUser(user);

        return toDto(contactInfoRepo.save(contactInfo));
    }

    public ContactInfoDto toDto(ContactInfo contactInfo) {

        return contactInfoMapper.toDto(contactInfo);
    }
}