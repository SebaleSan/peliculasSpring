package com.semana4.peliculas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaResponseDTO {

    private Long id;
    private String titulo;
    private Integer year;
    private String director;
    private String genero;
    private String sinopsis;


    
}
