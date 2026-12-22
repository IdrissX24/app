package com.app.product.application.query.product.getProduct;

import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;
import com.app.product.domain.model.Product;

import java.math.BigDecimal;

public record GetProductResponse(
        Long id,
        String name,
        String sku,
        String description,
        Boolean isActive,
        ProductType productType,
        ProductProfile productProfile,
        BigDecimal width,
        BigDecimal height,
        BigDecimal depth,
        BigDecimal weight
) {
    public static GetProductResponse from(Product product) {
        return new GetProductResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getIsActive(),
                product.getType(),
                product.getProductProfile(),
                product.getWidth(),
                product.getHeight(),
                product.getDepth(),
                product.getWeight()
        );
    }
}
