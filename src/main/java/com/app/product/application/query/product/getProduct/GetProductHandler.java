package com.app.product.application.query.product.getProduct;

import com.app.product.domain.bus.QueryHandler;
import com.app.product.domain.model.Product;
import com.app.product.domain.repository.ProductRepositoryInterface;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class GetProductHandler implements QueryHandler<GetProduct, GetProductResponse> {
    private ProductRepositoryInterface productRepository;

    @Transactional
    @Override
    public GetProductResponse handle(GetProduct query) {
        Product product = productRepository.findById(query.id()).orElseThrow(() -> new EntityNotFoundException("not found with id:" + query.id()));

        return GetProductResponse.from(product);
    }
}
