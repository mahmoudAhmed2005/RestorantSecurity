
package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.CategoryDto;
import com.restorant_springdemo.restorant.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "products", ignore = true)
    Category toEntity(CategoryDto categoryDto);

    CategoryDto toDto(Category category);

    List<Category> toEntityList(List<CategoryDto> categoryDtos);

    List<CategoryDto> toDtoList(List<Category> categories);
}
