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
public class ExampleTest {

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
            //Cria a compra com base no json de produtos
            Purchase p = FactoryPurchase.build("/productsExample.json");
            //Cria o método de pagamento para a compra
            PaymentMethod pay = new Pix();
            //Seta a API para ser o mock
            pay.setPaymentAPI(api);
            //Seta o método de pagamento da compra
            p.setPayment(pay);
            //Compara o preço com o resultado esperado
            assertEquals(72.89, p.getPrice());
            //Verifica se houve runtime exception(esperado conforme definido no setup)
            assertThrows(RuntimeException.class, p::pay);
        } catch (Exception e) {
            //Caso não exista arquivo /productsExample.json
            assertTrue(false);
        }
    }

    @Test 
    //Testa o mock do paymentMethod com valores definidos antes
    public void exampleMock() {
        //Cria o método de pagamento
        PaymentMethod p = new Pix();
        //Seta a api para ser o mock
        p.setPaymentAPI(api);
        //Verifica se as saídas esperadas estão realmente corretas
        assertTrue(p.pay(100.0));
        assertFalse(p.pay(0.0));
    }
}