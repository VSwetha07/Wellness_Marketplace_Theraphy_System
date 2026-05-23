package com.wellness.therapy.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private String userEmail;
    private List<CartItem> items;
    private double subtotal;
    private double tax;
    private double total;
}
