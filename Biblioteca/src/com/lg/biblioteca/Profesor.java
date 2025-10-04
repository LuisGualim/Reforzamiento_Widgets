package com.lg.biblioteca;

public class Profesor extends Usuario {

    public Profesor(String nombre, String carnet) {
        super(nombre, carnet);
    }

    @Override
    public void prestarLibro(Libro libro) {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            System.out.println("👨‍🏫 Profesor " + nombre + " ha tomado prestado el libro: " + libro.getTitulo());
        } else {
            System.out.println("⚠️ El libro '" + libro.getTitulo() + "' ya fue prestado.");
        }
    }
}