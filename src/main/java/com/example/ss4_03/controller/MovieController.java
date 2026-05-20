package com.example.ss4_03.controller;

import com.example.ss4_03.entity.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

     List<Movie> movieDatabase = new ArrayList<>(List.of(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.7),
            new Movie("M004", "The Godfather", "Crime", 9.2)
    ));
    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(@RequestParam(value = "genre", required = false) String genre) {

        if (genre == null || genre.trim().isEmpty()) {
            return movieDatabase;
        }

        return movieDatabase.stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        return movieDatabase.stream()
                .filter(movie -> movie.getMovieId().equalsIgnoreCase(movieId))
                .findFirst()
                .orElse(null);
    }
}
