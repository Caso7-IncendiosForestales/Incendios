package com.conaf.incendios.controller;

import com.conaf.incendios.model.Incendio;
import com.conaf.incendios.repository.IncendioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incendios")
@CrossOrigin(origins = "*") // Permite la integración con el frontend de manera global
public class IncendioController {

    @Autowired
    private IncendioRepository incendioRepository;

    // Obtener todos los registros de incendios
    @GetMapping
    public List<Incendio> getAllIncendios() {
        return incendioRepository.findAll();
    }

    // Crear un nuevo registro de incendio
    @PostMapping
    public ResponseEntity<Incendio> createIncendio(@RequestBody Incendio incendio) {
        Incendio nuevoIncendio = incendioRepository.save(incendio);
        return ResponseEntity.ok(nuevoIncendio);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incendio> getIncendioById(@PathVariable Long id) {
        return incendioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}