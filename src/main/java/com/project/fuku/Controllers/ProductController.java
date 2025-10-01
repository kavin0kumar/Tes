package com.project.fuku.Controllers;


import com.project.fuku.Models.Entity.Categories;
import com.project.fuku.Models.Entity.Products;
import com.project.fuku.Service.Products.ProductsService;
import com.project.fuku.dto.ProductsDto;
import com.project.fuku.mappers.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductsService productsService;


    @GetMapping("/products")
    public List<ProductsDto> getProducts() {
        return productsService.getAllProducts();
    }

    @GetMapping("/categories")
    public List<Categories> getCategories() {
        return productsService.getAllCategories();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductsDto> getProductById(@PathVariable int id) {
        return productsService.getProductById(id);
    }
}
