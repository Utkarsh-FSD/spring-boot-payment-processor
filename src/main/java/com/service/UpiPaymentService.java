package com.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("upiPayment")
@Primary
public class UpiPaymentService implements PaymentService {

    @Override
    public void pay(double amount, String currency) {
        System.out.println("Paid " + amount + " " + currency + " via UPI (Instant & Zero Fee).");
    }
}
