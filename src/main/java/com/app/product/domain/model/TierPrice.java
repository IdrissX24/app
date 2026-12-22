package com.app.product.domain.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class TierPrice {

    private Long id;
    private Integer quantity;
    private BigDecimal price;
    private Long productId;

}
