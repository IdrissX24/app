package com.app.product.infrastructure.persistance.repository.product;

import com.app.product.infrastructure.persistance.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ProductJpaRepositoryInterface extends JpaRepository<Product,Long>, JpaSpecificationExecutor<Product> {
    Optional<Product> findBySku(String sku);
}
