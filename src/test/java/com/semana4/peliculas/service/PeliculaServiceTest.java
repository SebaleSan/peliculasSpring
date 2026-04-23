package com.semana4.peliculas.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.semana4.peliculas.dto.PeliculaRequestDTO;
import com.semana4.peliculas.dto.PeliculaResponseDTO;
import com.semana4.peliculas.entity.PeliculaEntity;
import com.semana4.peliculas.repository.PeliculaRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests para PeliculaService")
public class PeliculaServiceTest {

    @Mock
    private PeliculaRepository peliculaRepository;

    @InjectMocks
    private PeliculaService peliculaService;

    private PeliculaEntity peliculaEntity;
    private PeliculaRequestDTO peliculaRequestDTO;


    @BeforeEach
    void setUp() {
        peliculaEntity = new PeliculaEntity(1L, "Title1", 2020, "Director1", "Genre1", "Synopsis1");
        peliculaRequestDTO = new PeliculaRequestDTO("Title1", 2020, "Director1", "Genre1", "Synopsis1");
    }



    @Test
    @DisplayName("Debería obtener todas las películas")
    void testObtenerTodas() {
        // Arrange
        PeliculaEntity entity1 = new PeliculaEntity(1L, "Title1", 2020, "Director1", "Genre1", "Synopsis1");
        PeliculaEntity entity2 = new PeliculaEntity(2L, "Title2", 2021, "Director2", "Genre2", "Synopsis2");
        List<PeliculaEntity> entities = Arrays.asList(entity1, entity2);
        when(peliculaRepository.findAll()).thenReturn(entities);

        // Act
        List<PeliculaResponseDTO> result = peliculaService.obtenerTodas();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Title1", result.get(0).getTitulo());
        assertEquals("Title2", result.get(1).getTitulo());
        verify(peliculaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería obtener una película por ID existente")
    void testObtenerPorId_Existente() {
        // Arrange
        PeliculaEntity entity = new PeliculaEntity(1L, "Title1", 2020, "Director1", "Genre1", "Synopsis1");
        when(peliculaRepository.findById(1L)).thenReturn(Optional.of(entity));

        // Act
        PeliculaResponseDTO result = peliculaService.obtenerPorId(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Title1", result.getTitulo());
        verify(peliculaRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Debería devolver null al obtener una película por ID no existente")
    void testObtenerPorId_NoExistente() {
        // Arrange
        when(peliculaRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        PeliculaResponseDTO result = peliculaService.obtenerPorId(1L);

        // Assert
        assertNull(result);
        verify(peliculaRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Debería crear una nueva película")
    void testCrearPelicula() {
        // Arrange
        PeliculaRequestDTO request = new PeliculaRequestDTO("Title1", 2020, "Director1", "Genre1", "Synopsis1");
        PeliculaEntity entityToSave = new PeliculaEntity();
        entityToSave.setTitulo("Title1");
        entityToSave.setYear(2020);
        entityToSave.setDirector("Director1");
        entityToSave.setGenero("Genre1");
        entityToSave.setSinopsis("Synopsis1");

        PeliculaEntity savedEntity = new PeliculaEntity(1L, "Title1", 2020, "Director1", "Genre1", "Synopsis1");
        when(peliculaRepository.save(any(PeliculaEntity.class))).thenReturn(savedEntity);

        // Act
        PeliculaResponseDTO result = peliculaService.crearPelicula(request);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Title1", result.getTitulo());
        verify(peliculaRepository, times(1)).save(any(PeliculaEntity.class));
    }
}