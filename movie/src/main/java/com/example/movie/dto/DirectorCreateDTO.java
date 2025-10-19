package com.example.movie.dto;

import jakarta.validation.constraints.NotBlank;

public class DirectorCreateDTO {

    @NotBlank
    private String name;

    public DirectorCreateDTO() {
    }

    public DirectorCreateDTO(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
