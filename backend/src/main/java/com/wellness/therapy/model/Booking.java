package com.wellness.therapy.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String therapist;

    @Column(name = "booking_date")
    private String date;

    @Column(name = "booking_time")
    private String time;
    private String customerName;
    private String customerEmail;
    private String mode;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private String paymentMethod;
    private String status = "Confirmed";
}
