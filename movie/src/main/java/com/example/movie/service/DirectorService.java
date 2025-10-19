package com.example.movie.service;

import com.example.movie.dto.DirectorCreateDTO;
import com.example.movie.dto.DirectorResponseDTO;
import com.example.movie.mapper.DirectorMapper;
import com.example.movie.model.Director;
import com.example.movie.repository.DirectorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DirectorService {

    private final DirectorRepository repo;

    public DirectorService(DirectorRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public DirectorResponseDTO create(DirectorCreateDTO dto) {
        Director d = DirectorMapper.toEntity(dto);
        Director saved = repo.save(d);
        return DirectorMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<DirectorResponseDTO> list() {
        return repo.findAll().stream()
                .map(DirectorMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DirectorResponseDTO get(Long id) {
        Director d = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Director not found"));
        return DirectorMapper.toResponse(d);
    }
}
