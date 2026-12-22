package com.app.product.application.bus;

import com.app.product.domain.bus.CommandHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class CommandBus {

    private final Map<Class<?>, CommandHandler<?, ?>> handlers;

    public CommandBus(List<CommandHandler<?, ?>> handlerList) {

        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        handler -> resolveCommandType(handler),
                        handler -> handler
                ));
    }

    @SuppressWarnings("unchecked")
    public <C, R> R dispatch(C command) {

        CommandHandler<C, R> handler =
                (CommandHandler<C, R>) handlers.get(command.getClass());

        if (handler == null) {
            throw new IllegalArgumentException(
                    "No handler found for " + command.getClass()
            );
        }

        return handler.handle(command);
    }

    private Class<?> resolveCommandType(
            CommandHandler<?, ?> handler) {

        // Resolve generic handler type
        // Can be implemented using Spring's
        // ResolvableType utility.
        throw new UnsupportedOperationException();
    }
}