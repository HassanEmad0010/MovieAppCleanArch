package com.movieapp.controller;

import com.movieapp.model.Movie;
import com.movieapp.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*") // Allow CORS for frontend integration
public class MovieController {

    private final MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/now-playing")
    public ResponseEntity<List<Movie>> getNowPlayingMovies() {
        try {
            List<Movie> movies = movieService.getNowPlayingMovies();
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/popular")
    public ResponseEntity<List<Movie>> getPopularMovies() {
        try {
            List<Movie> movies = movieService.getPopularMovies();
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/top-rated")
    public ResponseEntity<List<Movie>> getTopRatedMovies() {
        try {
            List<Movie> movies = movieService.getTopRatedMovies();
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // Reactive endpoints for better performance
    @GetMapping("/now-playing/reactive")
    public Mono<ResponseEntity<List<Movie>>> getNowPlayingMoviesReactive() {
        return movieService.getNowPlayingMoviesReactive()
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.internalServerError().build());
    }

    @GetMapping("/popular/reactive")
    public Mono<ResponseEntity<List<Movie>>> getPopularMoviesReactive() {
        return movieService.getPopularMoviesReactive()
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.internalServerError().build());
    }

    @GetMapping("/top-rated/reactive")
    public Mono<ResponseEntity<List<Movie>>> getTopRatedMoviesReactive() {
        return movieService.getTopRatedMoviesReactive()
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.internalServerError().build());
    }

    // Health check endpoint
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Movie API is running!");
    }
}