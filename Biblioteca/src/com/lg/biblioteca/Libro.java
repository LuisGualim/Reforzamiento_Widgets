package com.lg.biblioteca;

public class Libro {
	
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true; // Todos los libros inician disponibles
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

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInfo(int index) {
        System.out.println(index + ". " + titulo + " (" + autor + ", " + anio + ") - " +
                (disponible ? "Disponible ✅" : "Prestado ❌"));
    }
}

