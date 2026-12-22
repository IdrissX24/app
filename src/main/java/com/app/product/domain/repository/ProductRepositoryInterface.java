package com.app.product.domain.repository;

import com.app.product.application.query.product.getProducts.GetProducts;
import com.app.product.domain.model.Product;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryInterface {
    Optional<Product> findById(Long id);

    Optional<Product> findBySku(String sku);

    Product save(Product product);

    void saveAll(List<Product> products);

    void deleteById(Long id);

    Page<Product> findAll(GetProducts query);
}
