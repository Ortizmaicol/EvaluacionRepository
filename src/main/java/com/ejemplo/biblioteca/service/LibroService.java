
package com.ejemplo.biblioteca.service;

import com.ejemplo.biblioteca.model.Libro;
import com.ejemplo.biblioteca.repository.LibroRepository;
import com.ejemplo.biblioteca.exception.LibroNoEncontradoException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository repository;

    // Inyección de dependencias por constructor
    public LibroService(LibroRepository repository) {
        this.repository = repository;
    }

    // Listar todos los libros
    public List<Libro> listar() {

        return repository.findAll();
    }

    // Buscar libro por ID
    public Libro buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new LibroNoEncontradoException(
                                "No se encontró el libro con ID: " + id
                        )
                );
    }

    // Crear libro
    public Libro crear(Libro libro) {

        // Se evita utilizar un ID proporcionado por el cliente
        libro.setId(null);

        return repository.save(libro);
    }

    // Actualizar libro
    @Transactional
    public Libro actualizar(Long id, Libro datos) {

        // 1. Buscar el libro existente
        Libro libroExistente = buscarPorId(id);

        // 2. Copiar los nuevos valores
        libroExistente.setTitulo(datos.getTitulo());
        libroExistente.setAutor(datos.getAutor());
        libroExistente.setAnio(datos.getAnio());
        libroExistente.setDisponible(datos.isDisponible());

        // 3. Guardar los cambios
        return repository.save(libroExistente);
    }

    // Eliminar libro
    public void eliminar(Long id) {

        // Verificar que el libro exista
        Libro libro = buscarPorId(id);

        // Eliminarlo de la base de datos
        repository.delete(libro);
    }

    // Buscar por autor
    public List<Libro> buscarPorAutor(String autor) {

        return repository.findByAutor(autor);
    }

    // Buscar libros disponibles
    public List<Libro> buscarDisponibles() {

        return repository.findByDisponibleTrue();
    }

    // Buscar por título
    public List<Libro> buscarPorTitulo(String texto) {

        return repository.buscarPorTitulo(texto);
    }
}

