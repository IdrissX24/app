package com.app.product.domain.model;

import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@Getter @Setter @AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private String sku;
    private String description;
    private Boolean isActive;

    private ProductType type;
    private ProductProfile productProfile;

    private BigDecimal width;
    private BigDecimal height;
    private BigDecimal depth;
    private BigDecimal weight;

    private Set<ProductCategory> productCategories;
    private Set<File> files;
    private Image thumbnail;
    private Set<TierPrice> tierPrices;

    public BigDecimal calculatedPrice(Integer qte, BigDecimal price) {

        if (qte == null || qte < 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than or equal to zero"
            );
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than or equal to zero"
            );
        }

        return price.multiply(BigDecimal.valueOf(qte));
    }
}
