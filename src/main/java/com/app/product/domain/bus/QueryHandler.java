package com.app.product.domain.bus;

public interface QueryHandler<Q,R> {
    R handle(Q query);
}
