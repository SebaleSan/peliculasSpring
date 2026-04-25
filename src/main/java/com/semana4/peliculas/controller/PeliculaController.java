package com.semana4.peliculas.controller;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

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
        List<PeliculaResponseDTO> peliculas = peliculaService.obtenerTodas();
        peliculas.forEach(this::agregarLinks);
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/titulo")
    public ResponseEntity<List<PeliculaResponseDTO>> buscarPorTitulo(@RequestParam String titulo) {
        List<PeliculaResponseDTO> peliculas = peliculaService.buscarPorTitulo(titulo);
        peliculas.forEach(this::agregarLinks);
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/titulo-parcial")
    public ResponseEntity<List<PeliculaResponseDTO>> buscarPorTituloParcial(@RequestParam String titulo) {
        List<PeliculaResponseDTO> peliculas = peliculaService.buscarPorTituloParcial(titulo);
        peliculas.forEach(this::agregarLinks);
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> obtenerId(@PathVariable Long id) {
        PeliculaResponseDTO pelicula = peliculaService.obtenerPorId(id);
        if (pelicula == null) {
            return ResponseEntity.notFound().build();
        }
        agregarLinks(pelicula);
        return ResponseEntity.ok(pelicula);
    }


    @PostMapping()
    public ResponseEntity<PeliculaResponseDTO> crearPelicula(@Valid @RequestBody PeliculaRequestDTO request) {
        
        PeliculaResponseDTO peliculaCreada = peliculaService.crearPelicula(request);
        agregarLinks(peliculaCreada);
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaCreada);
    }
    




    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPelicula(@PathVariable Long id, @Valid @RequestBody PeliculaResponseDTO peliculaRequestDTO){

        PeliculaResponseDTO peliculaActualizada = peliculaService.actualizarPelicula(id, peliculaRequestDTO);
        if (peliculaActualizada != null) {
            agregarLinks(peliculaActualizada);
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


    private void agregarLinks(PeliculaResponseDTO pelicula) {
        pelicula.add(linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("peliculas"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).obtenerId(pelicula.getId())).withSelfRel());
        pelicula.add(linkTo(methodOn(PeliculaController.class).actualizarPelicula(pelicula.getId(), pelicula)).withRel("actualizar"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(pelicula.getId())).withRel("eliminar"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).buscarPorTitulo(pelicula.getTitulo())).withRel("buscar-por-titulo"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).buscarPorTituloParcial(pelicula.getTitulo())).withRel("buscar-por-titulo-parcial")); 
        
    }




    
}
