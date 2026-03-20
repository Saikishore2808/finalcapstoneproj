package com.nmscinemas.moviebooking.repository;

import com.nmscinemas.moviebooking.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {
    List<Theatre> findByLocationContainingIgnoreCase(String location);
}
