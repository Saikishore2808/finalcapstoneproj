package com.nmscinemas.moviebooking.controller;

import com.nmscinemas.moviebooking.model.Movie;
import com.nmscinemas.moviebooking.model.Show;
import com.nmscinemas.moviebooking.model.Theatre;
import com.nmscinemas.moviebooking.service.BookingService;
import com.nmscinemas.moviebooking.service.MovieService;
import com.nmscinemas.moviebooking.service.ShowService;
import com.nmscinemas.moviebooking.service.TheatreService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final MovieService movieService;
    private final TheatreService theatreService;
    private final ShowService showService;
    private final BookingService bookingService;

    public AdminController(MovieService movieService, TheatreService theatreService,
                           ShowService showService, BookingService bookingService) {
        this.movieService = movieService;
        this.theatreService = theatreService;
        this.showService = showService;
        this.bookingService = bookingService;
    }

    // Movie CRUD
    @PostMapping("/movies")
    public ResponseEntity<Movie> addMovie(@Valid @RequestBody Movie movie) {
        return ResponseEntity.ok(movieService.addMovie(movie));
    }

    @PutMapping("/movies/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @Valid @RequestBody Movie movie) {
        return ResponseEntity.ok(movieService.updateMovie(id, movie));
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.ok(Map.of("message", "Movie deleted successfully"));
    }

    // Theatre CRUD
    @PostMapping("/theatres")
    public ResponseEntity<Theatre> addTheatre(@Valid @RequestBody Theatre theatre) {
        return ResponseEntity.ok(theatreService.addTheatre(theatre));
    }

    @PutMapping("/theatres/{id}")
    public ResponseEntity<Theatre> updateTheatre(@PathVariable Long id, @Valid @RequestBody Theatre theatre) {
        return ResponseEntity.ok(theatreService.updateTheatre(id, theatre));
    }

    @DeleteMapping("/theatres/{id}")
    public ResponseEntity<?> deleteTheatre(@PathVariable Long id) {
        theatreService.deleteTheatre(id);
        return ResponseEntity.ok(Map.of("message", "Theatre deleted successfully"));
    }

    // Show CRUD
    @PostMapping("/shows")
    public ResponseEntity<Show> addShow(@Valid @RequestBody Show show) {
        return ResponseEntity.ok(showService.addShow(show));
    }

    @PutMapping("/shows/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable Long id, @Valid @RequestBody Show show) {
        return ResponseEntity.ok(showService.updateShow(id, show));
    }

    @DeleteMapping("/shows/{id}")
    public ResponseEntity<?> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.ok(Map.of("message", "Show deleted successfully"));
    }

    // All bookings for admin
    @GetMapping("/bookings")
    public ResponseEntity<?> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}
