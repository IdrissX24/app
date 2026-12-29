package com.app.unit;


import com.app.product.domain.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    private Product product;

    @BeforeEach
    public void setUp() {
        product = new Product(
                1L,
                "T-Shirt",
                "TSHIRT-001",
                "Cotton T-Shirt",
                true,
                null, // ProductType
                null, // ProductProfile
                BigDecimal.valueOf(30),
                BigDecimal.valueOf(40),
                BigDecimal.valueOf(2),
                BigDecimal.valueOf(0.5),
                Set.of(),
                Set.of(),
                null,
                Set.of()
        );
    }

    @Test
    @DisplayName("Should calculate product price correctly")
    public void shouldCalculatePrice() {

        // Arrange
        Integer quantity = 5;
        BigDecimal price = BigDecimal.valueOf(100);

        // Act
        BigDecimal result = product.calculatedPrice(quantity, price);

        // Assert
        assertEquals(
                0,
                BigDecimal.valueOf(500).compareTo(result)
        );
    }

    @Test
    @DisplayName("Should calculate zero when quantity is zero")
    public void shouldCalculateZeroPrice() {

        BigDecimal result = product.calculatedPrice(
                0,
                BigDecimal.valueOf(100)
        );

        assertEquals(0, BigDecimal.ZERO.compareTo(result));
    }

    @Test
    @DisplayName("Should calculate price with decimal values")
    public void shouldCalculateDecimalPrice() {

        BigDecimal price = new BigDecimal("19.99");

        BigDecimal result = product.calculatedPrice(3, price);

        assertEquals(
                0,
                new BigDecimal("59.97").compareTo(result)
        );
    }

    @Test
    @DisplayName("Should initialize product correctly")
    public void shouldInitializeProductCorrectly() {

        assertNotNull(product);

        assertEquals(1L, product.getId());
        assertEquals("T-Shirt", product.getName());
        assertEquals("TSHIRT-001", product.getSku());
        assertEquals("Cotton T-Shirt", product.getDescription());
        assertTrue(product.getIsActive());

        assertEquals(
                0,
                BigDecimal.valueOf(30).compareTo(product.getWidth())
        );
    }

    @Test
    @DisplayName("Should update product name")
    public void shouldUpdateProductName() {

        product.setName("Updated T-Shirt");

        assertEquals("Updated T-Shirt", product.getName());
    }

    @Test
    @DisplayName("Should update product active status")
    public void shouldUpdateProductStatus() {

        product.setIsActive(false);

        assertFalse(product.getIsActive());
    }
}
