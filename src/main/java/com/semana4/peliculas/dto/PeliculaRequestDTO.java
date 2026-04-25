package com.semana4.peliculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 1, max = 100, message = "El título debe tener entre 1 y 100 caracteres")
    private String titulo; 

    @NotNull(message = "El año es obligatorio")
    @Min(value = 1888, message = "El año debe ser mayor o igual a 1888")
    @Max(value = 2100, message = "El año debe ser menor o igual a 2100")
    private Integer year;

    @NotBlank(message = "El director es obligatorio")
    @Size(min = 1, max = 100, message = "Debe ingresar un nombre de director")
    private String director;
    
    @NotBlank(message = "El género es obligatorio")
    @Size(min = 1, max = 50, message = "Debe ingresar un género para la pelicula")
    private String genero;
    
    @NotBlank(message = "La sinopsis es obligatoria")
    @Size(min = 1, max = 500, message = "Ingrese una sinopsis para la pelicula")
    private String sinopsis;
}
