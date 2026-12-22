package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final FileMapper fileMapper;
    private final ImageMapper imageMapper;
    private final TierPriceMapper tierPriceMapper;
    private final ProductCategoryMapper productCategoryMapper;

    public Product toModel(com.app.product.infrastructure.persistance.entity.Product entity) {
        if (entity == null) return null;

        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getSku(),
                entity.getDescription(),
                entity.getIsActive(),
                entity.getType(),
                entity.getProductProfile(),
                entity.getWidth(),
                entity.getHeight(),
                entity.getDepth(),
                entity.getWeight(),
                entity.getProductCategories().stream()
                        .map(productCategoryMapper::toModel)
                        .collect(Collectors.toSet()),
                entity.getFiles().stream()
                        .map(fileMapper::toModel)
                        .collect(Collectors.toSet()),
                imageMapper.toModel(entity.getThumbnail()),
                entity.getTierPrices().stream()
                        .map(tierPriceMapper::toModel)
                        .collect(Collectors.toSet())
        );
    }

    public com.app.product.infrastructure.persistance.entity.Product toEntity(Product model) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.Product();

        entity.setId(model.getId());
        entity.setName(model.getName());
        entity.setSku(model.getSku());
        entity.setDescription(model.getDescription());
        entity.setIsActive(model.getIsActive());
        entity.setType(model.getType());
        entity.setProductProfile(model.getProductProfile());
        entity.setWidth(model.getWidth());
        entity.setHeight(model.getHeight());
        entity.setDepth(model.getDepth());
        entity.setWeight(model.getWeight());

        return entity;
    }
}