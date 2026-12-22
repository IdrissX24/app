package com.app.product.infrastructure.persistance.entity;

import com.app.product.domain.entity.ProductInterface;
import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Product implements ProductInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false, unique = true)
    private String sku;
    private String description;
    private Boolean isActive;
    @Enumerated(EnumType.STRING)
    private ProductType type;
    @Enumerated(EnumType.STRING)
    private ProductProfile productProfile;
    private BigDecimal width;
    private BigDecimal height;
    private BigDecimal depth;
    private BigDecimal weight;
    @OneToMany(mappedBy = "product", cascade = CascadeType.PERSIST)
    private Set<ProductCategory> productCategories = new HashSet<>();
    @OneToMany(mappedBy = "product")
    private Set<File> files = new HashSet<>();
    @OneToOne(mappedBy = "product")
    private Image thumbnail;
    @OneToMany(mappedBy = "product")
    private Set<TierPrice> tierPrices = new HashSet<>();
}
