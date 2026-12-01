package com.ejemplo.biblioteca.util;

import com.ejemplo.biblioteca.model.Libro;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    // Lista inicializada
    private final List<Libro> libros = new ArrayList<>();

    // Agregar un libro
    public void agregar(Libro libro) {

        libros.add(libro);
    }

    // Buscar libros por autor ignorando mayúsculas
    public List<Libro> buscarPorAutor(String autor) {

        List<Libro> resultado = new ArrayList<>();

        for (Libro libro : libros) {

            if (libro.getAutor() != null &&
                    libro.getAutor().equalsIgnoreCase(autor)) {

                resultado.add(libro);
            }
        }

        return resultado;
    }

    // Contar libros disponibles
    public int contarDisponibles() {

        int contador = 0;

        for (Libro libro : libros) {

            if (libro.isDisponible()) {

                contador++;
            }
        }

        return contador;
    }

    // Consultar todos los libros de la colección
    public List<Libro> getLibros() {

        return new ArrayList<>(libros);
    }
}
