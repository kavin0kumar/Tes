package com.project.fuku.Service.Products;

import com.project.fuku.Models.Entity.Categories;
import com.project.fuku.Models.Entity.Products;
import com.project.fuku.dto.ProductsDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductsService {
    List<ProductsDto> getAllProducts();
    List<Categories> getAllCategories();
    ResponseEntity<ProductsDto> getProductById(int id);

}
