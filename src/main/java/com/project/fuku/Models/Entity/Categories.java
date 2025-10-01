package com.project.fuku.Models.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name="categories")
@Getter
@Setter
@RequiredArgsConstructor
@NoArgsConstructor(force = true)
@ToString
public class Categories {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private final int categoryId;

    @Column(name="cat_name", nullable = false)
    private final String categoryName;

    @OneToMany(mappedBy = "categories", cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JsonManagedReference
    private List<Products> products;


    public void add(Products product) {
        if(products == null) products = new ArrayList<>();

        products.add(product);

        product.setCategories(this);
    }

}
