package com.app.product.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
public class Category {
    private Long id;
    private String name;
    private Boolean active;
}
