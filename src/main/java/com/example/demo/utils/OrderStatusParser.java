package com.example.demo.utils;

import com.example.demo.config.OrderConfig;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class OrderStatusParser {
    private final Set<String> allowed;

    public OrderStatusParser( OrderConfig cfg ) {
        this.allowed = Set.copyOf( cfg.allowedStatuses() );
    }

    public OrderStatus parse( String raw ) {
        if ( !allowed.contains( raw ) ) {
            throw new IllegalArgumentException( "Unsupported status: " + raw + " (allowed=" + allowed + ")" );
        }
        return new OrderStatus( raw );
    }
}
