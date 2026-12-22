package com.app.product.domain.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class ProductCategory {

    private Long id;
    private Long productId;
    private Long categoryId;
    private Boolean isActive;

}