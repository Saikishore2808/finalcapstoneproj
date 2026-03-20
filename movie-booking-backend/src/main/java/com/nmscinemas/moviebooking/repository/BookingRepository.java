package com.nmscinemas.moviebooking.repository;

import com.nmscinemas.moviebooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByShowId(Long showId);
    List<Booking> findByUserIdOrderByBookingDateDesc(Long userId);
}
