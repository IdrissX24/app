package com.app.product.event;

import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;

public record ProductCreatedEvent(
        Long productId,
        String name,
        ProductType productType,
        ProductProfile productProfile
) {
}
