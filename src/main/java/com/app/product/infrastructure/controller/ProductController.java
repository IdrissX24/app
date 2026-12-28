package com.app.product.infrastructure.controller;

import com.app.product.application.bus.QueryBus;
import com.app.product.application.query.product.getProduct.GetProduct;
import com.app.product.application.query.product.getProduct.GetProductResponse;
import com.app.product.application.query.product.getProducts.GetProducts;
import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;
import com.app.product.domain.model.Product;
import com.app.product.event.ProductCreatedEvent;
import com.app.product.messaging.ProductProducer;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;


@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private final QueryBus queryBus;
    private final ProductProducer productProducer;

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public Page<GetProductResponse> GetProductByCategoryId(@ModelAttribute GetProducts getProductsMessage) {
        return queryBus.dispatch(getProductsMessage);
    }

    @PostMapping("/test")
    public String test() {

        ProductCreatedEvent event = new ProductCreatedEvent(
                1L,
                "product 1",
                ProductType.Article,
                ProductProfile.Composite

        );

        productProducer.publish(event);

        return "Order event published successfully";
    }

    @GetMapping("/{id}")
    public GetProductResponse GetProduct(@PathVariable Long id) {
        return queryBus.dispatch(new GetProduct(id));
    }

}
