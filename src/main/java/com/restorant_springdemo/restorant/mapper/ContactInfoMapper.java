package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.ContactInfoDto;
import com.restorant_springdemo.restorant.model.ContactInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {

    @Mapping(target = "user", ignore = true)
    ContactInfo toEntity(ContactInfoDto contactInfoDto);

    @Mapping(source = "user.id", target = "userId")
    ContactInfoDto toDto(ContactInfo contactInfo);

}