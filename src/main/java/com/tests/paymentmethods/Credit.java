package com.tests.paymentmethods;

public class Credit extends PaymentMethod {
    @Override
    public double getPrice(double price) {
        return Math.round((price + price / 10) * 100) / 100.0;
    }
}
