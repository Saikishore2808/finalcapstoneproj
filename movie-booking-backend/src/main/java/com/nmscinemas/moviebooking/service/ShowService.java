package com.nmscinemas.moviebooking.service;

import com.nmscinemas.moviebooking.model.Show;
import com.nmscinemas.moviebooking.model.Movie;
import com.nmscinemas.moviebooking.model.Theatre;
import com.nmscinemas.moviebooking.repository.ShowRepository;
import com.nmscinemas.moviebooking.repository.MovieRepository;
import com.nmscinemas.moviebooking.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;

    public ShowService(ShowRepository showRepository, MovieRepository movieRepository,
                       TheatreRepository theatreRepository) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public Show getShowById(Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
    }

    public List<Show> getShowsByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }

    public List<Show> getShowsByTheatre(Long theatreId) {
        return showRepository.findByTheatreId(theatreId);
    }

    public List<Show> getShowsByMovieAndDate(Long movieId, String date) {
        return showRepository.findByMovieIdAndShowDate(movieId, date);
    }

    public Show addShow(Show show) {
        Theatre theatre = theatreRepository.findById(show.getTheatre().getId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));
        show.setAvailableSeats(theatre.getTotalSeats());
        return showRepository.save(show);
    }

    public Show updateShow(Long id, Show showDetails) {
        Show show = getShowById(id);
        show.setShowDate(showDetails.getShowDate());
        show.setShowTime(showDetails.getShowTime());
        show.setPrice(showDetails.getPrice());
        if (showDetails.getMovie() != null) {
            show.setMovie(showDetails.getMovie());
        }
        if (showDetails.getTheatre() != null) {
            show.setTheatre(showDetails.getTheatre());
        }
        return showRepository.save(show);
    }

    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }
}
