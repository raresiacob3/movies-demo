package com.example.movie.mapper;

import com.example.movie.dto.MovieCreateDTO;
import com.example.movie.dto.MovieResponseDTO;
import com.example.movie.dto.MovieUpdateDTO;
import com.example.movie.model.Movie;

public class MovieMapper {

    public static Movie toEntity(MovieCreateDTO dto){
        Movie m = new Movie();
        m.setTitle(dto.getTitle());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());
        m.setImdbId(dto.getImdbId());

        return m;
    }

    public static void updateEntity(MovieUpdateDTO dto, Movie m){
        m.setTitle(dto.getTitle());
        m.setReleaseYear(dto.getReleaseYear());
        m.setRating(dto.getRating());
        m.setImdbId(dto.getImdbId());

    }

    public static MovieResponseDTO toResponse(Movie m)
    {
        var d = m.getDirector();

        return new MovieResponseDTO(
                m.getId(),
                m.getTitle(),
                m.getReleaseYear(),
                m.getRating(),
                m.getImdbId(),
                d.getId()
        );

    }
}
