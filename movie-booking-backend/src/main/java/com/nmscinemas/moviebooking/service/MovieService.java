package com.nmscinemas.moviebooking.service;

import com.nmscinemas.moviebooking.model.Movie;
import com.nmscinemas.moviebooking.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreIgnoreCase(genre);
    }

    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguageIgnoreCase(language);
    }

    public List<Movie> filterMovies(String genre, String language) {
        if (genre != null && language != null) {
            return movieRepository.findByGenreIgnoreCaseAndLanguageIgnoreCase(genre, language);
        } else if (genre != null) {
            return movieRepository.findByGenreIgnoreCase(genre);
        } else if (language != null) {
            return movieRepository.findByLanguageIgnoreCase(language);
        }
        return movieRepository.findAll();
    }

    public List<Movie> searchMovies(String query) {
        return movieRepository.findByTitleContainingIgnoreCase(query);
    }

    public List<Movie> getUpcomingMovies() {
        return movieRepository.findByStatus("UPCOMING");
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public Movie updateMovie(Long id, Movie movieDetails) {
        Movie movie = getMovieById(id);
        movie.setTitle(movieDetails.getTitle());
        movie.setGenre(movieDetails.getGenre());
        movie.setLanguage(movieDetails.getLanguage());
        movie.setDuration(movieDetails.getDuration());
        movie.setRating(movieDetails.getRating());
        movie.setDescription(movieDetails.getDescription());
        movie.setPosterUrl(movieDetails.getPosterUrl());
        movie.setReleaseDate(movieDetails.getReleaseDate());
        movie.setStatus(movieDetails.getStatus());
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
