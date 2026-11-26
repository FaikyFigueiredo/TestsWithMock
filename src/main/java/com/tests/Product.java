package com.tests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Product {
    String name;
    double price;

    @JsonCreator
    public Product(
        @JsonProperty("name") String name,
        @JsonProperty("price") double price
    ){
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }
}
