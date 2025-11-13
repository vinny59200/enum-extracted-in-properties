package com.example.demo.controller;

import com.example.demo.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping( "/api/v1/orders" )
public class OrderController {

    private final OrderService service;

    public OrderController( OrderService service ) {
        this.service = service;
    }

    // Example: PUT /api/v1/orders/123/status?value=shipped
    @PutMapping( "/{id}/status" )
    public ResponseEntity<Void> updateStatus(
            @PathVariable String id,
            @RequestParam( "value" ) String statusValue ) {

        service.updateStatus( id, statusValue );
        return ResponseEntity.noContent()
                             .build();
    }

    // Optional: turn validation errors into HTTP 400
    @ExceptionHandler( IllegalArgumentException.class )
    public ResponseEntity<String> handleBadRequest( IllegalArgumentException ex ) {
        return ResponseEntity.badRequest()
                             .body( ex.getMessage() );
    }
}
