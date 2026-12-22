package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.ProductCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductCategoryMapper {

    public ProductCategory toModel(com.app.product.infrastructure.persistance.entity.ProductCategory entity) {
        if (entity == null) return null;

        return new ProductCategory(
                entity.getId(),
                entity.getProduct() != null ? entity.getProduct().getId() : null,
                entity.getCategory() != null ? entity.getCategory().getId() : null,
                entity.getIsActive()
        );
    }

    public com.app.product.infrastructure.persistance.entity.ProductCategory toEntity(ProductCategory model) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.ProductCategory();

        entity.setId(model.getId());
        entity.setIsActive(model.getIsActive());

        return entity;
    }
}
