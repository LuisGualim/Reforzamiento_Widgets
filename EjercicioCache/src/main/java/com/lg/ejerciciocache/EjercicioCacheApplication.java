package com.lg.ejerciciocache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching // ✅ Activa el sistema de caché
public class EjercicioCacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(EjercicioCacheApplication.class, args);
        System.out.println("🚀 Microservicio de Libros iniciado correctamente...");
    }
}