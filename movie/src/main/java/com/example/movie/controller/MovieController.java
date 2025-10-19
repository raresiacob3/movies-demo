package com.example.movie.controller;

import com.example.movie.dto.MovieCreateDTO;
import com.example.movie.dto.MovieResponseDTO;
import com.example.movie.dto.MovieUpdateDTO;
import com.example.movie.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovieResponseDTO create(@Valid @RequestBody MovieCreateDTO dto) {
        return service.create(dto);
    }

    // LIST
    @GetMapping
    public List<MovieResponseDTO> list() {
        return service.list();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public MovieResponseDTO get(@PathVariable Long id) {
        return service.get(id);
    }

    // UPDATE (PUT complet)
    @PutMapping("/{id}")
    public MovieResponseDTO update(@PathVariable Long id, @Valid @RequestBody MovieUpdateDTO dto) {
        return service.update(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
