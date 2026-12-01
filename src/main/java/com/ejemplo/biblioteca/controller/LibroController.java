
package com.ejemplo.biblioteca.controller;

import com.ejemplo.biblioteca.model.Libro;
import com.ejemplo.biblioteca.service.LibroService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    // Inyección por constructor
    public LibroController(LibroService service) {
        this.service = service;
    }

    // GET: Listar todos los libros
    @GetMapping
    public ResponseEntity<List<Libro>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    // GET: Buscar libro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST: Crear un libro
    @PostMapping
    public ResponseEntity<Libro> crear(
            @Valid @RequestBody Libro libro) {

        Libro nuevoLibro = service.crear(libro);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(nuevoLibro.getId())
                .toUri();

        return ResponseEntity
                .created(ubicacion)
                .body(nuevoLibro);
    }

    // PUT: Actualizar un libro
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Libro datos) {

        Libro actualizado = service.actualizar(id, datos);

        return ResponseEntity.ok(actualizado);
    }

    // DELETE: Eliminar un libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    // GET: Buscar libros por autor
    @GetMapping("/buscar/autor/{autor}")
    public ResponseEntity<List<Libro>> buscarPorAutor(
            @PathVariable String autor) {

        return ResponseEntity.ok(service.buscarPorAutor(autor));
    }

    // GET: Buscar libros por título
    @GetMapping("/buscar/titulo")
    public ResponseEntity<List<Libro>> buscarPorTitulo(
            @RequestParam String texto) {

        return ResponseEntity.ok(service.buscarPorTitulo(texto));
    }

    // GET: Consultar libros disponibles
    @GetMapping("/disponibles")
    public ResponseEntity<List<Libro>> disponibles() {

        return ResponseEntity.ok(service.buscarDisponibles());
    }
}
