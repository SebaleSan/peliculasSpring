package com.semana4.peliculas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.semana4.peliculas.dto.PeliculaRequestDTO;
import com.semana4.peliculas.dto.PeliculaResponseDTO;
import com.semana4.peliculas.entity.PeliculaEntity;
import com.semana4.peliculas.repository.PeliculaRepository;


@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

	public PeliculaService(PeliculaRepository peliculaRepository) {

		this.peliculaRepository = peliculaRepository;
	}



	public List<PeliculaResponseDTO> obtenerTodas() {
    List<PeliculaEntity> entidades = peliculaRepository.findAll();
	
    return entidades.stream().map(this::toDTO).toList();
}

	public PeliculaResponseDTO obtenerPorId(Long id) {

		Optional<PeliculaEntity> pelicula = peliculaRepository.findById(id);
		return pelicula.map(this::toDTO).orElse(null);
	}

	public PeliculaResponseDTO crearPelicula(PeliculaRequestDTO peliculaRequest) {

		PeliculaEntity peliculaEntity = new PeliculaEntity();
		peliculaEntity.setTitulo(peliculaRequest.getTitulo());
		peliculaEntity.setYear(peliculaRequest.getYear());
		peliculaEntity.setDirector(peliculaRequest.getDirector());
		peliculaEntity.setGenero(peliculaRequest.getGenero());
		peliculaEntity.setSinopsis(peliculaRequest.getSinopsis());

		PeliculaEntity peliculaGuardada = peliculaRepository.save(peliculaEntity);
		return toDTO(peliculaGuardada);
	}




	private PeliculaResponseDTO toDTO(PeliculaEntity pelicula) {

		return new PeliculaResponseDTO(pelicula.getId(),pelicula.getTitulo(), pelicula.getYear(), pelicula.getDirector(), pelicula.getGenero(), pelicula.getSinopsis());
	}

	

  


    
}
