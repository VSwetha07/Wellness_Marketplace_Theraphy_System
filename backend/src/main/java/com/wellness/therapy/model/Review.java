package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;
    private String productName;
    private int rating;
    private String headline;

    @Column(columnDefinition = "TEXT")
    private String reviewText;

    private String tags;
    private String imageUrl;
}
