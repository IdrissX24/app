package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryMapper {

    public Category toModel(
            com.app.product.infrastructure.persistance.entity.Category entity
    ) {
        if (entity == null) return null;

        return new Category(
                entity.getId(),
                entity.getName(),
                entity.getActive()
        );
    }

    public com.app.product.infrastructure.persistance.entity.Category toEntity(
            Category model
    ) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.Category();

        entity.setId(model.getId());
        entity.setName(model.getName());
        entity.setActive(model.getActive());

        return entity;
    }
}
