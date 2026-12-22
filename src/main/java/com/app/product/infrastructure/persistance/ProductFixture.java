package com.app.product.infrastructure.persistance;

import com.app.product.domain.model.Category;
import com.app.product.domain.model.Product;
import com.app.product.domain.model.ProductCategory;
import com.app.product.infrastructure.persistance.repository.category.CategoryRepository;
import com.app.product.infrastructure.persistance.repository.product.ProductRepository;
import lombok.AllArgsConstructor;
import org.instancio.Instancio;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.instancio.Select.field;

@Component
@AllArgsConstructor
public class ProductFixture {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public void load() {
        List<Category> categories = Instancio.ofList(Category.class)
                .size(5)
                .ignore(field(Category.class, "id"))
                .create();

        categoryRepository.saveAll(categories);

        List<Product> products = Instancio.ofList(Product.class)
                .size(50)
                .ignore(field(Product.class, "id"))
                .ignore(field(Product.class, "productCategories"))
                .set(field(Product.class, "isActive"), true)
                .generate(field(Product.class, "name"),
                        gen -> gen.string().length(5, 20))
                .create();

        products.forEach(product -> {
            List<Category> shuffled = new ArrayList<>(categories);
            Collections.shuffle(shuffled);

            Set<ProductCategory> productCategories = shuffled.subList(0, 2)
                    .stream()
                    .map(category -> new ProductCategory(null, product.getId(), category.getId(),true))
                    .collect(Collectors.toSet());

            product.setProductCategories(productCategories);
        });

        productRepository.saveAll(products);
    }
}
