package com.app.product.application.bus;

import com.app.product.domain.bus.QueryHandler;
import org.springframework.core.ResolvableType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class QueryBus {

    private final Map<Class<?>, QueryHandler<?, ?>> handlers;

    public QueryBus(List<QueryHandler<?, ?>> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        this::resolveQueryType,
                        handler -> handler
                ));
    }

    @SuppressWarnings("unchecked")
    public <Q, R> R dispatch(Q query) {

        QueryHandler<Q, R> handler =
                (QueryHandler<Q, R>) handlers.get(query.getClass());

        if (handler == null) {
            throw new IllegalArgumentException(
                    "No handler found for " + query.getClass()
            );
        }

        return handler.handle(query);
    }

    private Class<?> resolveQueryType(QueryHandler<?, ?> handler) {
        return ResolvableType.forClass(handler.getClass())
                .as(QueryHandler.class)
                .getGeneric(0)
                .resolve();
    }
}
