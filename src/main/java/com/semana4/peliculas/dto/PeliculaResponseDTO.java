package com.semana4.peliculas.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PeliculaResponseDTO extends RepresentationModel<PeliculaResponseDTO> {

    private Long id;
    private String titulo;
    private Integer year;
    private String director;
    private String genero;
    private String sinopsis;


    
}
