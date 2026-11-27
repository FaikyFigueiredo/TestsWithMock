package com.tests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tests.paymentmethods.Bill;
import com.tests.paymentmethods.Credit;
import com.tests.paymentmethods.Debit;
import com.tests.paymentmethods.PaymentMethod;
import com.tests.paymentmethods.Pix;

public class CommonBoughtsTest {
    
    PaymentAPI api;
    Purchase purchase;

    @BeforeEach
    void setUp() {
        //Cria o mock para emular o comportamento da api
        api = mock(PaymentAPI.class);

        //Seta o comportamento para cada valor processado pela API
        when(api.processPayment(485.49)).thenReturn(false);
        when(api.processPayment(416.13)).thenReturn(true);
        when(api.processPayment(508.61)).thenThrow(RuntimeException.class);
        when(api.processPayment(439.25)).thenThrow(RuntimeException.class);

        try {
            //Cria a compra com o JSON
            purchase = FactoryPurchase.build("/commonBoughts.json");
        } catch (Exception e) {
            //Caso JSON não exista
            System.out.println("[JSON] There's no file commonBoughts to test");
            assertTrue(false);
        }
    }

    @Test 
    void commonTestWithBill() {
        //Cria método de pagamento
        PaymentMethod payment = new Bill();
        //Seta a API para o pagamento
        payment.setPaymentAPI(api);
        //Seta o pagamento para a compra
        purchase.setPayment(payment);
        //Verifica as saídas
        assertEquals(485.49, purchase.getPrice());
        assertFalse(payment.pay(485.49));
    }
    
    @Test
    void commonTestWithCredit() {
        // Cria método de pagamento
        PaymentMethod payment = new Credit();
        // Seta a API para o pagamento
        payment.setPaymentAPI(api);
        // Seta o pagamento para a compra
        purchase.setPayment(payment);
        // Verifica as saídas
        assertEquals(508.61, purchase.getPrice());
        assertThrows(RuntimeException.class, purchase::pay);
    }
    
    @Test
    void commonTestWithPix() {
        PaymentMethod payment = new Pix();
        payment.setPaymentAPI(api);
        purchase.setPayment(payment);
        assertEquals(416.13, purchase.getPrice());
        assertTrue(payment.pay(416.13));
    }
    
    @Test
    void commonTestWithDebit() {
        PaymentMethod payment = new Debit();
        payment.setPaymentAPI(api);
        purchase.setPayment(payment);
        assertEquals(439.25, purchase.getPrice());
        assertThrows(RuntimeException.class, purchase::pay);
    }
}