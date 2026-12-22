package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.Image;
import org.springframework.stereotype.Component;

@Component
public class ImageMapper {

    public Image toModel(com.app.product.infrastructure.persistance.entity.Image entity) {
        if (entity == null) return null;

        return new Image(
                entity.getId(),
                entity.getFileName(),
                entity.getOriginalFileName(),
                entity.getFileExtension(),
                entity.getProduct() != null ? entity.getProduct().getId() : null
        );
    }

    public com.app.product.infrastructure.persistance.entity.Image toEntity(Image model) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.Image();

        entity.setId(model.getId());
        entity.setFileName(model.getFileName());
        entity.setOriginalFileName(model.getOriginalFileName());
        entity.setFileExtension(model.getFileExtension());

        return entity;
    }
}