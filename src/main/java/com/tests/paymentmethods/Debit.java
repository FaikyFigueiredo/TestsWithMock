package com.tests.paymentmethods;

public class Debit extends PaymentMethod {
    @Override
    public double getPrice(double price) {
        return Math.round((price - price / 20) * 100) / 100.0;
    }
}
