package com.project.fuku.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ProductsDto {
    private int productId;


    private String productName;


    private String productDescription;


    private float productPrice;


    private Integer discount;


    private String imgPath;


    private String brand;


    private int categoryId;
}
