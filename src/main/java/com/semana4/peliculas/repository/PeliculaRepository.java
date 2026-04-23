package com.semana4.peliculas.repository;
import com.semana4.peliculas.entity.*;
import com.semana4.peliculas.dto.*;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



@Repository
public interface PeliculaRepository extends JpaRepository<PeliculaEntity, Long> {


    @Query("SELECT p FROM PeliculaEntity p")
    List<PeliculaEntity> findAll();

     @Query("SELECT p FROM PeliculaEntity p WHERE p.id = :id")
    Optional<PeliculaEntity> findByIdPelicula(Long id);

    


}


