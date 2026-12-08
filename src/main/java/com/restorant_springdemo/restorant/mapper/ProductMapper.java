
package com.restorant_springdemo.restorant.mapper;

import com.restorant_springdemo.restorant.dto.ProductDto;
import com.restorant_springdemo.restorant.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "imagePath", target = "image_path")
    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductDto productDto);

    @Mapping(source = "image_path", target = "imagePath")
    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductDto toDto(Product product);

    List<Product> toEntityList(List<ProductDto> productDtos);

    List<ProductDto> toDtoList(List<Product> products);
}
