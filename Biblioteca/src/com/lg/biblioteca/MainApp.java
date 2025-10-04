package com.lg.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear lista de libros
        List<Libro> libros = new ArrayList<>();
        libros.add(new Libro("El Principito", "Antoine de Saint-Exupéry", 1943));
        libros.add(new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967));
        libros.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605));
        libros.add(new Libro("1984", "George Orwell", 1949));

        // Bienvenida
        System.out.println("=== 📚 SISTEMA DE GESTIÓN DE BIBLIOTECA ===");
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese su carnet: ");
        String carnet = sc.nextLine();

        // Elegir tipo de usuario
        System.out.println("Seleccione su tipo de usuario:");
        System.out.println("1. Estudiante");
        System.out.println("2. Profesor");
        int tipo = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        Usuario usuario;
        if (tipo == 2) {
            usuario = new Profesor(nombre, carnet);
        } else {
            usuario = new Estudiante(nombre, carnet);
        }

        int opcion;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver libros disponibles");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n📘 LIBROS EN EL SISTEMA:");
                    for (int i = 0; i < libros.size(); i++) {
                        libros.get(i).mostrarInfo(i + 1);
                    }
                    break;

                case 2:
                    System.out.println("\nSeleccione el número del libro que desea prestar:");
                    for (int i = 0; i < libros.size(); i++) {
                        libros.get(i).mostrarInfo(i + 1);
                    }
                    System.out.print("Número del libro: ");
                    int prestamo = sc.nextInt();
                    sc.nextLine();
                    if (prestamo >= 1 && prestamo <= libros.size()) {
                        usuario.prestarLibro(libros.get(prestamo - 1));
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 3:
                    System.out.println("\nSeleccione el número del libro que desea devolver:");
                    for (int i = 0; i < libros.size(); i++) {
                        libros.get(i).mostrarInfo(i + 1);
                    }
                    System.out.print("Número del libro: ");
                    int devolucion = sc.nextInt();
                    sc.nextLine();
                    if (devolucion >= 1 && devolucion <= libros.size()) {
                        usuario.devolverLibro(libros.get(devolucion - 1));
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 0:
                    System.out.println("👋 Gracias por usar el sistema, " + usuario.getNombre() + "!");
                    break;

                default:
                    System.out.println("❗ Opción no válida, intente de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }
}