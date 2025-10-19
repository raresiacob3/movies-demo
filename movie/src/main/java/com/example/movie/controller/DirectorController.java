package com.example.movie.controller;

import com.example.movie.dto.DirectorCreateDTO;
import com.example.movie.dto.DirectorResponseDTO;
import com.example.movie.service.DirectorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/directors")
public class DirectorController {

    private final DirectorService service;

    public DirectorController(DirectorService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DirectorResponseDTO create(@Valid @RequestBody DirectorCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<DirectorResponseDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public DirectorResponseDTO get(@PathVariable Long id) {
        return service.get(id);
    }
}
