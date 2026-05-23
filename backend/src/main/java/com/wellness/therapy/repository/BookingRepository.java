package com.wellness.therapy.repository;

import com.wellness.therapy.model.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    List<Booking> findByCustomerEmail(String customerEmail);
}
