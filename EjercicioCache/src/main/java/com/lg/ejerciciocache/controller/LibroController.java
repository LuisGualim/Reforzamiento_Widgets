package com.lg.ejerciciocache.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lg.ejerciciocache.model.Libro;
import com.lg.ejerciciocache.service.*;

@RestController
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // Endpoint GET /libros/{id}
    @GetMapping("/{id}")
    public Libro obtenerLibro(@PathVariable Long id) {
        System.out.println("📥 Petición recibida para libro con ID: " + id);
        return libroService.obtenerLibroPorId(id);
    }
}