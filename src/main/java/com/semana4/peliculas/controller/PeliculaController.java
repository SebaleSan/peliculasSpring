package com.semana4.peliculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.semana4.peliculas.dto.PeliculaRequestDTO;
import com.semana4.peliculas.dto.PeliculaResponseDTO;
import com.semana4.peliculas.service.PeliculaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

    @GetMapping("/titulo")
    public ResponseEntity<List<PeliculaResponseDTO>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(peliculaService.buscarPorTitulo(titulo));
    }

    @GetMapping("/titulo-parcial")
    public ResponseEntity<List<PeliculaResponseDTO>> buscarPorTituloParcial(@RequestParam String titulo) {
        return ResponseEntity.ok(peliculaService.buscarPorTituloParcial(titulo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> obtenerId(@PathVariable Long id) {
        return ResponseEntity.ok(peliculaService.obtenerPorId(id));
    }


    @PostMapping()
    public ResponseEntity<PeliculaResponseDTO> crearPelicula(@Valid @RequestBody PeliculaRequestDTO request) {
        
        PeliculaResponseDTO peliculaCreada = peliculaService.crearPelicula(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaCreada);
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
