package com.lg.biblioteca;

public class Estudiante extends Usuario {

    public Estudiante(String nombre, String carnet) {
        super(nombre, carnet);
    }

    @Override
    public void prestarLibro(Libro libro) {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            System.out.println("📚 Estudiante " + nombre + " ha prestado el libro: " + libro.getTitulo());
        } else {
            System.out.println("❌ El libro '" + libro.getTitulo() + "' no está disponible.");
        }
    }
}