package com.app.product.infrastructure.command;

import com.app.product.infrastructure.persistance.ProductFixture;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
        name = "app.fixtures.enabled",
        havingValue = "true"
)
public class FixtureRunner implements ApplicationRunner {
    private final ProductFixture productFixture;

    @Override
    public void run(ApplicationArguments args) {
        productFixture.load();
    }
}
