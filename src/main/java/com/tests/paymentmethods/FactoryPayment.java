package com.tests.paymentmethods;

public class FactoryPayment {
    public static PaymentMethod getPayment(String payment) {
        if (payment.toUpperCase().equals("PIX"))
            return new Pix();
        if (payment.toUpperCase().equals("DEBIT"))
            return new Debit();
        if (payment.toUpperCase().equals("CREDIT"))
            return new Credit();
        if (payment.toUpperCase().equals("BILL"))
            return new Bill();
        return null;
    }
}
