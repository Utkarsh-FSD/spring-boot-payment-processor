package com.processor;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.service.PaymentService;

@Component
public class OrderProcessor {

    private final PaymentService defaultPayment;
    private final PaymentService cardPayment;

    @Value("${store.name}")
    private String storeName;

    @Value("${store.currency}")
    private String currency;

    // Constructor Injection with @Primary (default) and @Qualifier (specific)
    public OrderProcessor(
            PaymentService defaultPayment,
            @Qualifier("cardPayment") PaymentService cardPayment) {
        this.defaultPayment = defaultPayment;
        this.cardPayment = cardPayment;
    }

    public void checkoutDefault(String item, double amount) {
        System.out.println("--- " + storeName + " | Default Checkout (" + item + ") ---");
        defaultPayment.pay(amount, currency);
    }

    public void checkoutWithCard(String item, double amount) {
        System.out.println("--- " + storeName + " | Card Checkout (" + item + ") ---");
        cardPayment.pay(amount, currency);
    }
}
