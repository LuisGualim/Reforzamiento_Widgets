package com.lg.ejerciciocache.model;

public class Libro {

	 private Long id;
	    private String titulo;
	    private String autor;
	    private int anio;

	    // Constructor
	    public Libro(Long id, String titulo, String autor, int anio) {
	        this.id = id;
	        this.titulo = titulo;
	        this.autor = autor;
	        this.anio = anio;
	    }

	    // Getters (para que Spring pueda serializar el objeto a JSON)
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

	    // Opcional: toString para mostrar info en consola
	    @Override
	    public String toString() {
	        return "Libro [id=" + id + ", titulo=" + titulo + ", autor=" + autor + ", anio=" + anio + "]";
	    }
	}