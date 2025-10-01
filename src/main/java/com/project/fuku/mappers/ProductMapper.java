package com.project.fuku.mappers;

import com.project.fuku.Models.Entity.Products;
import com.project.fuku.dto.ProductsDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductsDto toProdDto(Products products);
}
