package com.project.fuku.Models.DAO;

import com.project.fuku.Models.Entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriesDAO extends JpaRepository<Categories, Integer> {
}
