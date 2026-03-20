package com.nmscinemas.moviebooking.controller;

import com.nmscinemas.moviebooking.model.Theatre;
import com.nmscinemas.moviebooking.service.TheatreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @GetMapping
    public ResponseEntity<List<Theatre>> getAllTheatres() {
        return ResponseEntity.ok(theatreService.getAllTheatres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Theatre> getTheatreById(@PathVariable Long id) {
        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Theatre>> searchByLocation(@RequestParam String location) {
        return ResponseEntity.ok(theatreService.searchByLocation(location));
    }
}
