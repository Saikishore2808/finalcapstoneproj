package com.nmscinemas.moviebooking.repository;

import com.nmscinemas.moviebooking.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenreIgnoreCase(String genre);
    List<Movie> findByLanguageIgnoreCase(String language);
    List<Movie> findByGenreIgnoreCaseAndLanguageIgnoreCase(String genre, String language);
    List<Movie> findByStatus(String status);
    List<Movie> findByTitleContainingIgnoreCase(String title);
}
