package com.saurav.reactive.mapper;

import com.saurav.reactive.dto.ProductDto;
import com.saurav.reactive.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);

    Product toEntity(ProductDto dto);
}
