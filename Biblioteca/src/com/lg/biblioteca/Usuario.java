package com.lg.biblioteca;

public abstract class Usuario {
    protected String nombre;
    protected String carnet;

    public Usuario(String nombre, String carnet) {
        this.nombre = nombre;
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarnet() {
        return carnet;
    }

    public abstract void prestarLibro(Libro libro);
    
    public void devolverLibro(Libro libro) {
        if (!libro.isDisponible()) {
            libro.setDisponible(true);
            System.out.println(nombre + " ha devuelto el libro: " + libro.getTitulo() + " 📗");
        } else {
            System.out.println("El libro " + libro.getTitulo() + " ya estaba disponible. ❗");
        }
    }
}
