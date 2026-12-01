
package com.ejemplo.biblioteca.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Column(nullable = false)
    private String autor;

    @Min(value = 1450, message = "El año mínimo permitido es 1450")
    @Max(value = 2100, message = "El año máximo permitido es 2100")
    private int anio;

    private boolean disponible;

    // Constructor vacío obligatorio para JPA
    public Libro() {
    }

    // Constructor con todos los atributos
    public Libro(Long id, String titulo, String autor,
                 int anio, boolean disponible) {

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = disponible;
    }

    // Constructor sin ID para crear libros nuevos
    public Libro(String titulo, String autor,
                 int anio, boolean disponible) {

        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = disponible;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Descripción del libro
    public String descripcion() {

        return titulo + " (" + autor + ", " + anio + ")";
    }
}
