package com.app.product.infrastructure.mapper;

import com.app.product.domain.model.TierPrice;
import org.springframework.stereotype.Component;

@Component
public class TierPriceMapper {

    public TierPrice toModel(com.app.product.infrastructure.persistance.entity.TierPrice entity) {
        if (entity == null) return null;

        return new TierPrice(
                entity.getId(),
                entity.getQuantity(),
                entity.getPrice(),
                entity.getProduct() != null ? entity.getProduct().getId() : null
        );
    }

    public com.app.product.infrastructure.persistance.entity.TierPrice toEntity(TierPrice model) {
        if (model == null) return null;

        var entity = new com.app.product.infrastructure.persistance.entity.TierPrice();

        entity.setId(model.getId());
        entity.setQuantity(model.getQuantity());
        entity.setPrice(model.getPrice());

        return entity;
    }
}