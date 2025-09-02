package com.movieapp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Movie {
    private int id;
    private String title;
    
    @JsonProperty("backdrop_path")
    private String backdropPath;
    
    private String overview;
    
    @JsonProperty("vote_average")
    private double voteAvg;
    
    @JsonProperty("genre_ids")
    private List<Integer> genreIds;

    // Default constructor
    public Movie() {}

    // Constructor with all fields
    public Movie(int id, String title, String backdropPath, String overview, 
                 double voteAvg, List<Integer> genreIds) {
        this.id = id;
        this.title = title;
        this.backdropPath = backdropPath;
        this.overview = overview;
        this.voteAvg = voteAvg;
        this.genreIds = genreIds;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBackdropPath() {
        return backdropPath;
    }

    public void setBackdropPath(String backdropPath) {
        this.backdropPath = backdropPath;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public double getVoteAvg() {
        return voteAvg;
    }

    public void setVoteAvg(double voteAvg) {
        this.voteAvg = voteAvg;
    }

    public List<Integer> getGenreIds() {
        return genreIds;
    }

    public void setGenreIds(List<Integer> genreIds) {
        this.genreIds = genreIds;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", backdropPath='" + backdropPath + '\'' +
                ", overview='" + overview + '\'' +
                ", voteAvg=" + voteAvg +
                ", genreIds=" + genreIds +
                '}';
    }
}