package com.tests.paymentmethods;

import com.tests.PaymentAPI;

public abstract class PaymentMethod {
    PaymentAPI api;

    public abstract double getPrice(double price);
    
    public void setPaymentAPI(PaymentAPI api){
        this.api = api;
    }

    public boolean pay(double price) throws RuntimeException{
        return api.processPayment(price);
    }
}