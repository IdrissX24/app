package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.File;
import org.springframework.stereotype.Component;

@Component
public class FileMapper {

    public File toModel(com.app.product.infrastructure.persistance.entity.File entity) {
        if (entity == null) return null;

        return new File(
                entity.getId(),
                entity.getFileName(),
                entity.getOriginalFileName(),
                entity.getFilePath(),
                entity.getFileSize(),
                entity.getFileExtension(),
                entity.getProduct() != null ? entity.getProduct().getId() : null
        );
    }

    public com.app.product.infrastructure.persistance.entity.File toEntity(File model) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.File();

        entity.setId(model.getId());
        entity.setFileName(model.getFileName());
        entity.setOriginalFileName(model.getOriginalFileName());
        entity.setFilePath(model.getFilePath());
        entity.setFileSize(model.getFileSize());
        entity.setFileExtension(model.getFileExtension());

        return entity;
    }
}
