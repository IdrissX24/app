package com.app.product.infrastructure.controller;

import com.app.product.application.bus.QueryBus;
import com.app.product.application.query.product.getProduct.GetProduct;
import com.app.product.application.query.product.getProduct.GetProductResponse;
import com.app.product.application.query.product.getProducts.GetProducts;
import com.app.product.domain.model.Product;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;


@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private final QueryBus queryBus;

    @GetMapping("")
    public Page<GetProductResponse> GetProductByCategoryId(@ModelAttribute GetProducts getProductsMessage) {
        return queryBus.dispatch(getProductsMessage);
    }

    @GetMapping("/{id}")
    public GetProductResponse GetProduct(@PathVariable Long id) {
        return queryBus.dispatch(new GetProduct(id));
    }


}
