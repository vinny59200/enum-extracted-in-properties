package com.example.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Set;

// Read allowed values from config
@ConfigurationProperties( prefix = "orders" )
public record OrderConfig(Set<String> allowedStatuses) {
}
