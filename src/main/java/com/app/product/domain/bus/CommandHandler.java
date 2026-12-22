package com.app.product.domain.bus;

public interface CommandHandler<C,R> {
    R handle(C command);
}
