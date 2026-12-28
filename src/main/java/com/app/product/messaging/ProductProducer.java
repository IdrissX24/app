package com.app.product.messaging;

import com.app.config.RabbitMQConfig;
import com.app.product.event.ProductCreatedEvent;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ProductProducer {
    private final RabbitTemplate rabbitTemplate;

    public void publish(ProductCreatedEvent event) {

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.PRODUCT_EXCHANGE,
                RabbitMQConfig.PRODUCT_ROUTING_KEY,
                event
        );

    }
}
