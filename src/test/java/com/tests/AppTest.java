package com.tests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tests.paymentmethods.PaymentMethod;
import com.tests.paymentmethods.Pix;

/**
 * Unit test for simple App.
 */
public class AppTest {

    PaymentAPI api;

    @BeforeEach 
    void setUp() {
        //Cria objeto mock para emular seus métodos
        this.api = mock(PaymentAPI.class);

        //Define o que deve ser retornado em cada valor
        when(api.processPayment(100.00)).thenReturn(true);
        when(api.processPayment(0.00)).thenReturn(false);
        when(api.processPayment(72.89)).thenThrow(new RuntimeException("ERROR, TIME OUT"));
    }

    @Test 
    public void exampleTestJson() {
        try {
            Purchase p = FactoryPurchase.build("/productsExample.json");
            PaymentMethod pay = new Pix();
            pay.setPaymentAPI(api);
            p.setPayment(pay);
            assertEquals(72.89, p.getPrice());
            assertThrows(RuntimeException.class, p::pay);
        } catch (Exception e) {
            //Caso não exista arquivo /productsExample.json
            assertTrue(false);
        }
    }

    @Test 
    public void exampleMock() {
        //Testa o mock do paymentMethod com valores definidos antes
        PaymentMethod p = new Pix();
        p.setPaymentAPI(api);
        assertTrue(p.pay(100.0));
        assertFalse(p.pay(0.0));
    }
}
