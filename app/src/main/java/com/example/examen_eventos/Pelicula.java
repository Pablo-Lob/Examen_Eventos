package com.example.examen_eventos;

import java.io.Serializable;

public class Pelicula implements Serializable {
    private String titulo;
    private String director;
    private String actores;
    private String portada;

    // Constructor vacío
    public Pelicula() {}

    public Pelicula(String titulo, String director, String actores, String portada) {
        this.titulo = titulo;
        this.director = director;
        this.actores = actores;
        this.portada = portada;
    }
    // Getters y Setter
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getActores() {
        return actores;
    }

    public void setActores(String actores) {
        this.actores = actores;
    }

    public String getPortada() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }
}
