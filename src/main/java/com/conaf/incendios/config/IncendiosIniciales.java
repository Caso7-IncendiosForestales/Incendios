package com.conaf.incendios.config;

import com.conaf.incendios.model.Incendio;
import com.conaf.incendios.repository.IncendioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class IncendiosIniciales implements CommandLineRunner {

    @Autowired
    private IncendioRepository incendioRepository;

    @Override
    public void run(String... args) throws Exception {
        // Valida la existencia previa de registros para evitar duplicidad de datos
        if (incendioRepository.count() == 0) {
            incendioRepository.save(new Incendio("Valparaíso, Sector Placilla", "ALTA", "ACTIVO", LocalDateTime.now()));
            incendioRepository.save(new Incendio("Biobío, Sector Chiguayante", "CRÍTICA", "ACTIVO", LocalDateTime.now().minusHours(5)));
            System.out.println(">>> Persistencia: Datos iniciales de incendios cargados exitosamente.");
        }
    }
}