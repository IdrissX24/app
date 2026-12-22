package com.app.product.infrastructure.persistance.repository.product;

import com.app.product.application.query.product.getProducts.GetProducts;
import com.app.product.domain.model.Product;
import com.app.product.domain.repository.ProductRepositoryInterface;
import com.app.product.infrastructure.mapper.ProductMapper;
import jakarta.persistence.criteria.Predicate;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.StreamSupport;

@Repository
@AllArgsConstructor
public class ProductRepository implements ProductRepositoryInterface {
    private final ProductJpaRepositoryInterface jpaRepository;
    private final ProductMapper productMapper;

    @Override
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id).map(productMapper::toModel);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return jpaRepository.findBySku(sku).map(productMapper::toModel);
    }

    @Override
    public Page<Product> findAll(
            GetProducts query
    ) {
        Pageable pageable = PageRequest.of(
                query.page(),
                query.size(),
                Sort.by(
                        Sort.Direction.fromString(query.sortDirection()),
                        query.sortBy()
                )
        );

        Specification<com.app.product.infrastructure.persistance.entity.Product> specification = (root, criteriaQuery, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (query.search() != null && !query.search().isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + query.search().toLowerCase() + "%"
                        )
                );
            }

            if (query.categoryId() != null) {
                predicates.add(
                        cb.equal(
                                root.join("productCategories").get("id"),
                                query.categoryId()
                        )
                );

                criteriaQuery.distinct(true);
            }

            if (query.profile() != null) {
                predicates.add(cb.equal(root.get("profile"), query.profile()));
            }

            if (query.type() != null) {
                predicates.add(cb.equal(root.get("type"), query.type()));
            }

            if (query.isActive() != null) {
                predicates.add(cb.equal(root.get("isActive"), query.isActive()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return jpaRepository.findAll(specification, pageable).map(productMapper::toModel);
    }

    @Override
    public Product save(Product product) {
        var entity = productMapper.toEntity(product);
        var savedEntity = jpaRepository.save(entity);

        return productMapper.toModel(savedEntity);
    }

    @Override
    public void saveAll(List<Product> products) {
        List<com.app.product.infrastructure.persistance.entity.Product> productsEntities
                = products.stream().map(productMapper::toEntity).toList();
        jpaRepository.saveAll(productsEntities);
    }

    @Override
    public void deleteById(Long id) {

    }
}
