package com.example.movie.service;

import com.example.movie.dto.MovieCreateDTO;
import com.example.movie.dto.MovieResponseDTO;
import com.example.movie.dto.MovieUpdateDTO;
import com.example.movie.mapper.MovieMapper;
import com.example.movie.model.Director;
import com.example.movie.model.Movie;
import com.example.movie.repository.DirectorRepository;
import com.example.movie.repository.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepo;
    private final DirectorRepository directorRepo;

    public MovieService(MovieRepository movieRepo, DirectorRepository directorRepo) {
        this.movieRepo = movieRepo;
        this.directorRepo = directorRepo;
    }

    @Transactional
    public MovieResponseDTO create(MovieCreateDTO dto){
       if (movieRepo.existsByImdbId(dto.getImdbId())){
           throw new IllegalArgumentException("Imdb id already exists");
       }
       Director director = directorRepo.findById(dto.getDirectorId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Director not found"));

       Movie m = MovieMapper.toEntity(dto);
        m.setDirector(director);

        Movie saved = movieRepo.save(m);
        return MovieMapper.toResponse(saved);
    }

    @Transactional
    public List<MovieResponseDTO> list(){
        return movieRepo.findAll().stream()
                .map(MovieMapper::toResponse)
                .toList();
    }

    @Transactional
    public MovieResponseDTO get(Long id){
        Movie m = movieRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));

        return  MovieMapper.toResponse(m);
    }

    @Transactional
    public MovieResponseDTO update(Long id, MovieUpdateDTO dto){
        Movie m = movieRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("IMDB id laready exists"));

        if (!dto.getDirectorId().equals(m.getDirector().getId())) {
            Director newDir = directorRepo.findById(dto.getDirectorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Director not found"));
            m.setDirector(newDir);
        }

        // mapează câmpurile simple
        MovieMapper.updateEntity(dto, m);

        // Hibernate face UPDATE la commit (dirty checking)
        return MovieMapper.toResponse(m);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        Movie m = movieRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));
        movieRepo.delete(m);
    }

}
