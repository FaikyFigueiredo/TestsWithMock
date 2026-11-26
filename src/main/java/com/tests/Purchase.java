package com.tests;

import java.util.ArrayList;
import java.util.List;

import com.tests.paymentmethods.FactoryPayment;
import com.tests.paymentmethods.PaymentMethod;

public class Purchase {
    List<Product> products;
    PaymentMethod paymentMethod;

    public Purchase() {
        products = new ArrayList<Product>();
    }

    public void setPayment(String payment) {
        paymentMethod = FactoryPayment.getPayment(payment);
    }

    public void setPayment(PaymentMethod payment) {
        paymentMethod = payment;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getPrice() {
        double total = 0;
        for (Product product : products)
            total += product.getPrice();
        return paymentMethod.getPrice(total);
    }

    public void pay() throws RuntimeException{
        try{
            paymentMethod.pay(this.getPrice());
        } catch (RuntimeException r) {
            r.printStackTrace();
            System.out.println("[Payment] Something gone wrong with the API");
            throw new RuntimeException("[Payment] TimeOut");
        }
    }
}