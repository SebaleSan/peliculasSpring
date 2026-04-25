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


	public List<PeliculaResponseDTO> buscarPorTitulo(String titulo) {
	 	return peliculaRepository.findByTitulo(titulo).stream().map(this::toDTO).toList();
	}

	public List<PeliculaResponseDTO> buscarPorTituloParcial(String titulo) {
		return peliculaRepository.findByTituloContainingIgnoreCase(titulo).stream().map(this::toDTO).toList();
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

	public List<PeliculaResponseDTO> crearPeliculas(List<PeliculaResponseDTO> peliculasRequestDTO) {
		List<PeliculaEntity> peliculasEntities = peliculasRequestDTO.stream().map(dto -> {
			PeliculaEntity peliculaEntity = new PeliculaEntity();
			peliculaEntity.setTitulo(dto.getTitulo());
			peliculaEntity.setYear(dto.getYear());
			peliculaEntity.setDirector(dto.getDirector());
			peliculaEntity.setGenero(dto.getGenero());
			peliculaEntity.setSinopsis(dto.getSinopsis());
			return peliculaEntity;
		}).toList();

		List<PeliculaEntity> peliculasGuardadas = peliculaRepository.saveAll(peliculasEntities);
		return peliculasGuardadas.stream().map(this::toDTO).toList();
	}

	public boolean eliminarPelicula(Long id) {
		if (peliculaRepository.existsById(id)) {
			peliculaRepository.deleteById(id);
			return true;
		}
		return false;
	}

	private PeliculaResponseDTO toDTO(PeliculaEntity pelicula) {
		return new PeliculaResponseDTO(pelicula.getId(),pelicula.getTitulo(), pelicula.getYear(), pelicula.getDirector(), pelicula.getGenero(), pelicula.getSinopsis());
	}

	public PeliculaResponseDTO actualizarPelicula(Long id, PeliculaResponseDTO peliculaRequestDTO) {
		Optional<PeliculaEntity> peliculaExistente = peliculaRepository.findById(id);
		if (peliculaExistente.isPresent()) {
			PeliculaEntity peliculaEntity = peliculaExistente.get();
			peliculaEntity.setTitulo(peliculaRequestDTO.getTitulo());
			peliculaEntity.setYear(peliculaRequestDTO.getYear());
			peliculaEntity.setDirector(peliculaRequestDTO.getDirector());
			peliculaEntity.setGenero(peliculaRequestDTO.getGenero());
			peliculaEntity.setSinopsis(peliculaRequestDTO.getSinopsis());

			PeliculaEntity peliculaActualizada = peliculaRepository.save(peliculaEntity);
			return toDTO(peliculaActualizada);
		}
		return null;
	}
}
