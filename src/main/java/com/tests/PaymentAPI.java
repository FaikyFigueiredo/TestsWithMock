package com.tests;

public class PaymentAPI {
    String cardNumber, securityCode, passwd;

    public PaymentAPI() {
        cardNumber = "123.123.123-12";
        securityCode = "123";
        passwd = "1234";
    }

    public boolean processPayment(double price) throws RuntimeException{
        return true;
    }
}
