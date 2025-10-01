package com.project.fuku.Service.Products;

import com.project.fuku.Models.DAO.CategoriesDAO;
import com.project.fuku.Models.DAO.ProductsDAO;
import com.project.fuku.Models.Entity.Categories;
import com.project.fuku.Models.Entity.Products;
import com.project.fuku.Service.Products.ProductsService;
import com.project.fuku.dto.ProductsDto;
import com.project.fuku.mappers.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductsService {
    private final ProductsDAO productsDAO;
    private final CategoriesDAO categoriesDAO;
    private final ProductMapper productMapper;

    @Override
    public List<ProductsDto> getAllProducts() {
        return productsDAO.findAll()
                .stream()
                .map(productMapper::toProdDto)
                .toList();
    }

    @Override
    public List<Categories> getAllCategories() {
        return categoriesDAO.findAll();
    }

    @Override
    public ResponseEntity<ProductsDto> getProductById(int id) {
        Products product = productsDAO.findById(id).orElse(null);

        if(product == null) return ResponseEntity.notFound().build();

        ProductsDto productsDto = productMapper.toProdDto(product);
        return ResponseEntity.ok(productsDto);
    }
}
