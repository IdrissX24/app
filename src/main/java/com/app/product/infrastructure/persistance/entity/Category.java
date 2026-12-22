package com.app.product.infrastructure.persistance.entity;

import com.app.product.domain.entity.CategoryInterface;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Category implements CategoryInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String name;
    private Boolean active;
    @OneToMany(mappedBy = "category")
    private Set<ProductCategory> productCategories = new HashSet<>();
}
