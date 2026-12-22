package com.app.product.infrastructure.persistance.repository.category;

import com.app.product.infrastructure.persistance.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJpaRepositoryInterface extends JpaRepository<Category, Long> {
}
