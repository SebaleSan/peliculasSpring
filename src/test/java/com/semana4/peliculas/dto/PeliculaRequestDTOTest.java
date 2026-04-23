package com.semana4.peliculas.dto;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

@DisplayName("Tests para PeliculaRequestDTO")
public class PeliculaRequestDTOTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }   

    @Test
    @DisplayName("Debería validar un DTO válido")
    void testValidDTO() {
        // Arrange
        PeliculaRequestDTO dto = new PeliculaRequestDTO("Title", 2020, "Director", "Genre", "Synopsis");

        // Act
        Set<ConstraintViolation<PeliculaRequestDTO>> violations = validator.validate(dto);

        // Assert
        assertTrue(violations.isEmpty());
        assertEquals("Title", dto.getTitulo());
        assertEquals(2020, dto.getYear());
    }

    @Test
    @DisplayName("Debería validar un DTO con título vacío")
    void testInvalidDTO_EmptyTitle() {
        // Arrange
        PeliculaRequestDTO dto = new PeliculaRequestDTO("", 2020, "Director", "Genre", "Synopsis");

        // Act
        Set<ConstraintViolation<PeliculaRequestDTO>> violations = validator.validate(dto);

        // Assert
        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
        assertEquals("El título es obligatorio", violations.iterator().next().getMessage());
    }

    @Test
    @DisplayName("Debería validar un DTO con año inválido")
    void testInvalidDTO_InvalidYear() {
        // Arrange
        PeliculaRequestDTO dto = new PeliculaRequestDTO("Title", 1800, "Director", "Genre", "Synopsis");

        // Act
        Set<ConstraintViolation<PeliculaRequestDTO>> violations = validator.validate(dto);

        // Assert
        assertFalse(violations.isEmpty());
        
    }

    @Test
    void testInvalidDTO_EmptyDirector() {
        // Arrange
        PeliculaRequestDTO dto = new PeliculaRequestDTO("Title",2020, "", "Genre", "Synopsis");

        // Act
        Set<ConstraintViolation<PeliculaRequestDTO>> violations = validator.validate(dto);

        // Assert
        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
        assertEquals("El director es obligatorio", violations.iterator().next().getMessage());
    }

    @Test
    void testInvalidDTO_EmptyGenero() {
        // Arrange
        PeliculaRequestDTO dto = new PeliculaRequestDTO("Title", 2020, "Director", "", "Synopsis");

        // Act
        Set<ConstraintViolation<PeliculaRequestDTO>> violations = validator.validate(dto);

        // Assert
        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
        assertEquals("El género es obligatorio", violations.iterator().next().getMessage());
    }
}