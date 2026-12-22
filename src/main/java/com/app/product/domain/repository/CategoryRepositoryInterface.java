package com.app.product.domain.repository;

import com.app.product.domain.model.Category;


public interface CategoryRepositoryInterface {
    void saveAll(Iterable<Category> models);
}
