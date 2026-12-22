package com.app.product.application.query.product.getProducts;

public record GetProducts(
        Integer page,
        Integer size,
        String search,
        Long categoryId,
        String profile,
        String type,
        Boolean isActive,
        String sortBy,
        String sortDirection
) {
    public GetProducts {
        page = page == null ? 0 : page;
        size = size == null ? 10 : size;
        sortBy = sortBy == null ? "id" : sortBy;
        sortDirection = sortDirection == null ? "ASC" : sortDirection;
    }
}
