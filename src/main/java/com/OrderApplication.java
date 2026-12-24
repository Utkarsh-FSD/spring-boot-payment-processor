package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.processor.OrderProcessor;

@SpringBootApplication
public class OrderApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(OrderApplication.class, args);

        OrderProcessor processor = context.getBean(OrderProcessor.class);
        processor.checkoutDefault("Wireless Headphones", 2499.0);
        processor.checkoutWithCard("Mechanical Keyboard", 4599.0);
    }
}
