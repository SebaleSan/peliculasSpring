package com.semana4.peliculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.semana4.peliculas.dto.PeliculaResponseDTO;
import com.semana4.peliculas.service.PeliculaService;


import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> obtenerTodas() {

        return ResponseEntity.ok(peliculaService.obtenerTodas());
    }

    @GetMapping("/buscar-titulo")
    public ResponseEntity<List<PeliculaResponseDTO>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(peliculaService.buscarPorTitulo(titulo));
    }

    // @GetMapping("/buscar-director")
    // public ResponseEntity<List<PeliculaResponseDTO>> buscarPorDirector(@RequestParam String director) {
    //     return ResponseEntity.ok(peliculaService.buscarPorDirector(director));
    // }

    // @GetMapping("/buscar-genero")
    // public ResponseEntity<List<PeliculaResponseDTO>> buscarPorGenero(@RequestParam String genero) {
    //     return ResponseEntity.ok(peliculaService.buscarPorGenero(genero));
    // }

    // @GetMapping("/buscar-anio-lanzamiento")
    // public ResponseEntity<List<PeliculaResponseDTO>> buscarPorAnioLanzamiento(@RequestParam String anioLanzamiento) {
    //     return ResponseEntity.ok(peliculaService.buscarPorAnioLanzamiento(anioLanzamiento));
    // }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> obtenerId(@PathVariable Long id) {
        return ResponseEntity.ok(peliculaService.obtenerPorId(id));
    }


    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> crearPelicula(@RequestBody PeliculaResponseDTO peliculaRequestDTO) {
        PeliculaResponseDTO nuevaPelicula = peliculaService.crearPelicula(peliculaRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaPelicula);
        
    }

    @PostMapping("/peliculas")
    public ResponseEntity<List<PeliculaResponseDTO>> crearPeliculas(@RequestBody List<PeliculaResponseDTO> peliculasRequestDTO) {
    List<PeliculaResponseDTO> nuevasPeliculas = peliculaService.crearPeliculas(peliculasRequestDTO);
    return ResponseEntity.status(HttpStatus.CREATED).body(nuevasPeliculas);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPelicula(@PathVariable Long id, @Valid @RequestBody PeliculaResponseDTO peliculaRequestDTO){

        PeliculaResponseDTO peliculaActualizada = peliculaService.actualizarPelicula(id, peliculaRequestDTO);
        if (peliculaActualizada != null) {
            return ResponseEntity.ok(peliculaActualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPelicula(@PathVariable Long id) { 
        boolean eliminado = peliculaService.eliminarPelicula(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    




    
}
