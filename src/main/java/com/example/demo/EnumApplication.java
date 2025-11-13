package com.example.demo;

import com.example.demo.config.OrderConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties( OrderConfig.class )
@SpringBootApplication
public class EnumApplication {

    public static void main( String[] args ) {
        SpringApplication.run( EnumApplication.class, args );
    }

}
