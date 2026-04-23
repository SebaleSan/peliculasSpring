package com.semana4.peliculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PeliculaRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @NotBlank(message = "El año es obligatorio")
    @Min(value = 1888, message = "El año debe ser mayor o igual a 1888")
    private Integer year;

    @NotBlank(message = "El director es obligatorio")
    private String director;

    @NotBlank(message = "El género es obligatorio")
    private String genero;

    private String sinopsis;






    
}
