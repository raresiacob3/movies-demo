package com.example.movie.mapper;

import com.example.movie.dto.DirectorCreateDTO;
import com.example.movie.dto.DirectorResponseDTO;
import com.example.movie.model.Director;

public class DirectorMapper {

    public static Director toEntity(DirectorCreateDTO dto)
    {
        Director d = new Director();
        d.setName(dto.getName());

        return d;
    }

    public static DirectorResponseDTO toResponse(Director d){

        return new DirectorResponseDTO(
                d.getName(),
                d.getId()
        );
    }
}
