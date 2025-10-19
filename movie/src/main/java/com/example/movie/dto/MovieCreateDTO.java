package com.example.movie.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MovieCreateDTO {
    @NotBlank
    private String title;

    @Min(0)
    private Integer releaseYear;

    @Min(0)
    private double rating;

    @NotBlank
    private String imdbId;

    @NotNull
    private Long directorId;

    public MovieCreateDTO() {
    }

    public MovieCreateDTO(String title, Integer releaseYear, double rating, String imdbId, Long directorId) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.imdbId = imdbId;
        this.directorId = directorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImdbId() {
        return imdbId;
    }

    public void setImdbId(String imdbId) {
        this.imdbId = imdbId;
    }

    public Long getDirectorId() {
        return directorId;
    }

    public void setDirectorId(Long directorId) {
        this.directorId = directorId;
    }
}
