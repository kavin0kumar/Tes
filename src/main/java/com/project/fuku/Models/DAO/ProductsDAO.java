package com.project.fuku.Models.DAO;

import com.project.fuku.Models.Entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductsDAO extends JpaRepository<Products, Integer> {

}
