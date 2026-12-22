package com.app.product.infrastructure.persistance.repository.category;

import com.app.product.domain.model.Category;
import com.app.product.domain.repository.CategoryRepositoryInterface;
import com.app.product.infrastructure.mapper.CategoryMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.StreamSupport;

@Repository
@AllArgsConstructor
public class CategoryRepository implements CategoryRepositoryInterface {
    private final CategoryJpaRepositoryInterface categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public void saveAll(Iterable<Category> models) {
        List<com.app.product.infrastructure.persistance.entity.Category> modelList = StreamSupport
                .stream(models.spliterator(), false)
                .map(categoryMapper::toEntity)
                .toList();

        categoryRepository.saveAll(modelList);
    }
}
