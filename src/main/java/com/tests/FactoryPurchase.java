package com.tests;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class FactoryPurchase {

    public static Purchase build(String path) throws Exception {
        Purchase purchase = new Purchase();
        ObjectMapper mapper = new ObjectMapper();
        InputStream stream = FactoryPurchase.class.getResourceAsStream(path);
        try {
            for (Product p : mapper.readValue(stream, new TypeReference<List<Product>>() {}))
                purchase.addProduct(p);
        } catch (IOException e) {
            e.printStackTrace();
            throw new Exception("[JSON] File not found");
        }
        return purchase;
    }
}