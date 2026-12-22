package com.app.product.application.query.product.getProducts;

import com.app.product.application.query.product.getProduct.GetProductResponse;
import com.app.product.domain.bus.QueryHandler;
import com.app.product.domain.repository.ProductRepositoryInterface;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import org.springframework.data.domain.*;

@Component
@AllArgsConstructor
public class GetProductsHandler implements QueryHandler<GetProducts, Page<GetProductResponse>> {
    private ProductRepositoryInterface productRepository;

    @Override
    public Page<GetProductResponse> handle(GetProducts query) {
        return productRepository.findAll(query).map(GetProductResponse::from);
    }
}
