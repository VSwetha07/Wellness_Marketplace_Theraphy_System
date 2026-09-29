package com.wellness.therapy.repository;

import com.wellness.therapy.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByOrderByRatingDesc();
    List<Review> findByUserEmail(String userEmail);
}
