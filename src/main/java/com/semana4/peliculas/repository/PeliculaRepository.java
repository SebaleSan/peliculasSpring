package com.semana4.peliculas.repository;
import com.semana4.peliculas.entity.*;
import com.semana4.peliculas.dto.*;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface PeliculaRepository extends JpaRepository<PeliculaEntity, Long> {

    //Buscar por titulo
    List<PeliculaEntity> findByTitulo(String titulo);

    //Buscar por titulo parcial
    List<PeliculaEntity> findByTituloContainingIgnoreCase(String titulo);

    //Buscar por director
    PeliculaEntity findByDirector(String director);

    //Buscar por genero
    PeliculaEntity findByGenero(String genero);

    //Buscar por año de lanzamiento
    PeliculaEntity findByYear(Integer year);

    //Buscar por año de lanzamiento mayor a
    PeliculaEntity findByYearGreaterThan(Integer year);
}

