package com.nmscinemas.moviebooking.service;

import com.nmscinemas.moviebooking.model.Theatre;
import com.nmscinemas.moviebooking.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }

    public Theatre getTheatreById(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found with id: " + id));
    }

    public List<Theatre> searchByLocation(String location) {
        return theatreRepository.findByLocationContainingIgnoreCase(location);
    }

    public Theatre addTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    public Theatre updateTheatre(Long id, Theatre theatreDetails) {
        Theatre theatre = getTheatreById(id);
        theatre.setName(theatreDetails.getName());
        theatre.setLocation(theatreDetails.getLocation());
        theatre.setTotalSeats(theatreDetails.getTotalSeats());
        return theatreRepository.save(theatre);
    }

    public void deleteTheatre(Long id) {
        theatreRepository.deleteById(id);
    }
}
