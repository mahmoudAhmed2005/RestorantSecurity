package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.ContactInfoDto;
import com.restorant_springdemo.restorant.model.ContactInfo;
import com.restorant_springdemo.restorant.model.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "٢٠٢٦-١٢-٠٦T١٧:٥٣:٢٣+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.2 (Eclipse Adoptium)"
)
@Component
public class ContactInfoMapperImpl implements ContactInfoMapper {

    @Override
    public ContactInfo toEntity(ContactInfoDto contactInfoDto) {
        if ( contactInfoDto == null ) {
            return null;
        }

        ContactInfo contactInfo = new ContactInfo();

        contactInfo.setId( contactInfoDto.getId() );
        contactInfo.setName( contactInfoDto.getName() );
        contactInfo.setEmail( contactInfoDto.getEmail() );
        contactInfo.setSubject( contactInfoDto.getSubject() );
        contactInfo.setMessage( contactInfoDto.getMessage() );

        return contactInfo;
    }

    @Override
    public ContactInfoDto toDto(ContactInfo contactInfo) {
        if ( contactInfo == null ) {
            return null;
        }

        ContactInfoDto contactInfoDto = new ContactInfoDto();

        contactInfoDto.setUserId( contactInfoUserId( contactInfo ) );
        contactInfoDto.setId( contactInfo.getId() );
        contactInfoDto.setName( contactInfo.getName() );
        contactInfoDto.setEmail( contactInfo.getEmail() );
        contactInfoDto.setSubject( contactInfo.getSubject() );
        contactInfoDto.setMessage( contactInfo.getMessage() );

        return contactInfoDto;
    }

    private Long contactInfoUserId(ContactInfo contactInfo) {
        if ( contactInfo == null ) {
            return null;
        }
        User user = contactInfo.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
