package com.app.product.messaging;

import com.app.config.RabbitMQConfig;
import com.app.product.event.ProductCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ProductConsumer {
    @RabbitListener(queues = RabbitMQConfig.PRODUCT_QUEUE)
    public void consume(ProductCreatedEvent event) {

        System.out.println("Received new order!");

        System.out.println("Product ID: " + event.productId());
        System.out.println("Product name: " + event.name());
        System.out.println("Product profile: " + event.productProfile().toString());
        System.out.println("Product type: " + event.productType().toString());

        // Business logic here
    }
}
