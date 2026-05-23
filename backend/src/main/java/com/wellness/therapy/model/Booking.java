package com.wellness.therapy.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "bookings")
public class Booking {
    @Id
    private String id;
    private String therapist;
    private String date;
    private String time;
    private String customerName;
    private String customerEmail;
    private String mode;
    private String notes;
    private String paymentMethod;
}
