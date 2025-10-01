package com.project.fuku.Models.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="products")
@Getter
@Setter
@NoArgsConstructor(force = true)
@RequiredArgsConstructor
@ToString
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private final int productId;

    @Column(name="prod_name")
    private final String productName;

    @Column(name="prod_description")
    private final String productDescription;

    @Column(name="prod_price")
    private final float productPrice;

    @Column(name="discount")
    private final Integer discount;

    @Column(name="prod_img")
    private final String imgPath;

    @Column(name="brand")
    private final String brand;

    @Column(name="cat_id", insertable = false, updatable = false)
    private final int categoryId;


    @ManyToOne()
    @JoinColumn(name = "cat_id", nullable = false)
    @JsonBackReference
    private Categories categories;


}
