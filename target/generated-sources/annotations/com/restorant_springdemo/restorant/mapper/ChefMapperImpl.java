package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.ChefDto;
import com.restorant_springdemo.restorant.model.Chef;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "٢٠٢٦-١٢-٠٦T١٧:٥٣:٢٣+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.2 (Eclipse Adoptium)"
)
@Component
public class ChefMapperImpl implements ChefMapper {

    @Override
    public Chef toEntity(ChefDto chefDto) {
        if ( chefDto == null ) {
            return null;
        }

        Chef chef = new Chef();

        chef.setId( chefDto.getId() );
        chef.setName( chefDto.getName() );
        chef.setSpecialization( chefDto.getSpecialization() );
        chef.setLogoPath( chefDto.getLogoPath() );
        chef.setFaceLink( chefDto.getFaceLink() );
        chef.setTwitterLink( chefDto.getTwitterLink() );
        chef.setInstagramLink( chefDto.getInstagramLink() );

        return chef;
    }

    @Override
    public ChefDto toDto(Chef chef) {
        if ( chef == null ) {
            return null;
        }

        ChefDto chefDto = new ChefDto();

        chefDto.setId( chef.getId() );
        chefDto.setName( chef.getName() );
        chefDto.setSpecialization( chef.getSpecialization() );
        chefDto.setLogoPath( chef.getLogoPath() );
        chefDto.setFaceLink( chef.getFaceLink() );
        chefDto.setTwitterLink( chef.getTwitterLink() );
        chefDto.setInstagramLink( chef.getInstagramLink() );

        return chefDto;
    }

    @Override
    public List<ChefDto> toDtoList(List<Chef> chefs) {
        if ( chefs == null ) {
            return null;
        }

        List<ChefDto> list = new ArrayList<ChefDto>( chefs.size() );
        for ( Chef chef : chefs ) {
            list.add( toDto( chef ) );
        }

        return list;
    }

    @Override
    public List<Chef> toEntityList(List<ChefDto> chefDtos) {
        if ( chefDtos == null ) {
            return null;
        }

        List<Chef> list = new ArrayList<Chef>( chefDtos.size() );
        for ( ChefDto chefDto : chefDtos ) {
            list.add( toEntity( chefDto ) );
        }

        return list;
    }
}
