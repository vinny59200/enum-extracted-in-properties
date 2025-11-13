package com.example.demo.service;

import com.example.demo.utils.OrderStatus;
import com.example.demo.utils.OrderStatusParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final Logger            log = LoggerFactory.getLogger( OrderService.class );
    private final        OrderStatusParser parser;

    public OrderService( OrderStatusParser parser ) {
        this.parser = parser;
    }

    public void updateStatus( String orderId, String rawStatus ) {
        log.info( "Updating order {} status to '{}'", orderId, rawStatus );
        OrderStatus status = parser.parse( rawStatus ); // validated against config
        // ... persist, publish event, etc.
        log.info( "Order {} status successfully updated to '{}'", orderId, status.value() );

    }
}
