package com.nmscinemas.moviebooking.service;

import com.nmscinemas.moviebooking.dto.BookingRequest;
import com.nmscinemas.moviebooking.model.Booking;
import com.nmscinemas.moviebooking.model.Show;
import com.nmscinemas.moviebooking.model.User;
import com.nmscinemas.moviebooking.repository.BookingRepository;
import com.nmscinemas.moviebooking.repository.ShowRepository;
import com.nmscinemas.moviebooking.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, ShowRepository showRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking createBooking(String userEmail, BookingRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));

        if (show.getAvailableSeats() < request.getNumberOfSeats()) {
            throw new RuntimeException("Not enough seats available");
        }

        show.setAvailableSeats(show.getAvailableSeats() - request.getNumberOfSeats());
        showRepository.save(show);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setSeats(request.getSeats());
        booking.setNumberOfSeats(request.getNumberOfSeats());
        booking.setTotalAmount(request.getTotalAmount());
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");
        booking.setTransactionId(request.getTransactionId());

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUserIdOrderByBookingDateDesc(user.getId());
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional
    public Booking cancelBooking(Long id, String userEmail) {
        Booking booking = getBookingById(id);
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!booking.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to cancel this booking");
        }

        booking.setStatus("CANCELLED");

        Show show = booking.getShow();
        show.setAvailableSeats(show.getAvailableSeats() + booking.getNumberOfSeats());
        showRepository.save(show);

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookedSeatsByShow(Long showId) {
        return bookingRepository.findByShowId(showId);
    }
}
