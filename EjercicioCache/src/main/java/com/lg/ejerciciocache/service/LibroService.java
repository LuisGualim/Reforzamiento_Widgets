package com.lg.ejerciciocache.service;
import java.util.HashMap;
import java.util.Map;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.lg.ejerciciocache.model.*;

@Service
public class LibroService {

    // Simulación de una "base de datos" en memoria
    private static final Map<Long, Libro> BD_SIMULADA = new HashMap<>();

    // Bloque estático: carga inicial de datos
    static {
        BD_SIMULADA.put(1L, new Libro(1L, "El Principito", "Antoine de Saint-Exupéry", 1943));
        BD_SIMULADA.put(2L, new Libro(2L, "Cien Años de Soledad", "Gabriel García Márquez", 1967));
        BD_SIMULADA.put(3L, new Libro(3L, "1984", "George Orwell", 1949));
        BD_SIMULADA.put(4L, new Libro(4L, "Don Quijote de la Mancha", "Miguel de Cervantes", 1605));
    }

    // Método que obtiene un libro por ID
    // ⚡ La anotación @Cacheable almacena el resultado en caché
    @Cacheable("libros")
    public Libro obtenerLibroPorId(Long id) {
        System.out.println("⏳ Consultando libro desde la base de datos...");
        try {
            Thread.sleep(3000); // Simula una consulta lenta
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return BD_SIMULADA.get(id);
    }
}