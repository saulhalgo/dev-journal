package com.devjournal.app.model;

public class Entrada {
    private long id;
    private String titulo;
    private String contenido;

    // Constructor vacío (Spring Boot lo necesita)
    public Entrada() {
    }

    public Entrada(long id, String titulo, String contenido) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}




