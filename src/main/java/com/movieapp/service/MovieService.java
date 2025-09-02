package com.movieapp.service;

import com.movieapp.config.TmdbConfig;
import com.movieapp.model.Movie;
import com.movieapp.model.TmdbResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class MovieService {

    private final WebClient webClient;
    private final TmdbConfig tmdbConfig;

    @Autowired
    public MovieService(WebClient tmdbWebClient, TmdbConfig tmdbConfig) {
        this.webClient = tmdbWebClient;
        this.tmdbConfig = tmdbConfig;
    }

    public List<Movie> getNowPlayingMovies() {
        try {
            TmdbResponse response = webClient
                    .get()
                    .uri("/movie/now_playing?api_key=" + tmdbConfig.getApiKey())
                    .retrieve()
                    .bodyToMono(TmdbResponse.class)
                    .block();

            return response != null ? response.getResults() : List.of();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Error fetching now playing movies: " + e.getMessage());
        }
    }

    public List<Movie> getPopularMovies() {
        try {
            TmdbResponse response = webClient
                    .get()
                    .uri("/movie/popular?api_key=" + tmdbConfig.getApiKey())
                    .retrieve()
                    .bodyToMono(TmdbResponse.class)
                    .block();

            return response != null ? response.getResults() : List.of();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Error fetching popular movies: " + e.getMessage());
        }
    }

    public List<Movie> getTopRatedMovies() {
        try {
            TmdbResponse response = webClient
                    .get()
                    .uri("/movie/top_rated?api_key=" + tmdbConfig.getApiKey())
                    .retrieve()
                    .bodyToMono(TmdbResponse.class)
                    .block();

            return response != null ? response.getResults() : List.of();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Error fetching top rated movies: " + e.getMessage());
        }
    }

    // Reactive versions for better performance
    public Mono<List<Movie>> getNowPlayingMoviesReactive() {
        return webClient
                .get()
                .uri("/movie/now_playing?api_key=" + tmdbConfig.getApiKey())
                .retrieve()
                .bodyToMono(TmdbResponse.class)
                .map(TmdbResponse::getResults)
                .onErrorReturn(List.of());
    }

    public Mono<List<Movie>> getPopularMoviesReactive() {
        return webClient
                .get()
                .uri("/movie/popular?api_key=" + tmdbConfig.getApiKey())
                .retrieve()
                .bodyToMono(TmdbResponse.class)
                .map(TmdbResponse::getResults)
                .onErrorReturn(List.of());
    }

    public Mono<List<Movie>> getTopRatedMoviesReactive() {
        return webClient
                .get()
                .uri("/movie/top_rated?api_key=" + tmdbConfig.getApiKey())
                .retrieve()
                .bodyToMono(TmdbResponse.class)
                .map(TmdbResponse::getResults)
                .onErrorReturn(List.of());
    }
}