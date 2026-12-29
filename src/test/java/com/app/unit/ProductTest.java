package com.app.unit;


import com.app.product.domain.enums.ProductProfile;
import com.app.product.domain.enums.ProductType;
import com.app.product.domain.model.Product;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    public void calculatePrice() {
        Product product = new Product(
                1L,
                "Mug",
                "MUG-001",
                "Personalized ceramic mug",
                true,
                ProductType.Article,
                ProductProfile.Composite,
                new BigDecimal("10.00"),
                new BigDecimal("12.00"),
                new BigDecimal("8.00"),
                new BigDecimal("0.50"),
                Set.of(),
                Set.of(),
                null,
                Set.of()
        );

        BigDecimal price = product.calculatedPrice(100, BigDecimal.valueOf(24.99));
        assertEquals(new BigDecimal("2499.00"),price);
    }
}
