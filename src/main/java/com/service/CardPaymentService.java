package com.service;

import org.springframework.stereotype.Service;

@Service("cardPayment")
public class CardPaymentService implements PaymentService {

    @Override
    public void pay(double amount, String currency) {
        System.out.println("Paid " + amount + " " + currency + " via Credit/Debit Card (2% Cashback Applied).");
    }
}
