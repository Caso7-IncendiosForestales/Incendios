package com.conaf.incendios.controller;

import com.conaf.incendios.model.Incendio;
import com.conaf.incendios.repository.IncendioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/incendios")
@Tag(name = "Control de Incendios")
public class IncendioController {

    @Autowired
    private IncendioRepository incendioRepository;

    @Operation(summary = "Obtener todos los focos de incendio")
    @ApiResponse(responseCode = "200", description = "Lista de incendios forestales obtenida exitosamente")
    @GetMapping
    public List<Incendio> obtenerTodos() {
        return incendioRepository.findAll();
    }

    @Operation(summary = "Registrar un nuevo foco de incendio")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Foco de incendio registrado exitosamente en el sistema",
            content = @Content(mediaType = "application/json", 
            schema = @Schema(implementation = Incendio.class),
            examples = @ExampleObject(
                name = "Ejemplo de Incendio Activo",
                value = "{\"sector\": \"Valparaíso Alta\", \"hectareasAfectadas\": 4.5, \"estado\": \"ACTIVO\", \"prioridad\": \"ALTA\"}"
            ))),
        @ApiResponse(responseCode = "400", description = "Error en los datos geográficos o de origen enviados")
    })
    @PostMapping
    public ResponseEntity<Incendio> crearIncendio(@RequestBody Incendio incendio) {
        try {
            Incendio nuevoIncendio = incendioRepository.save(incendio);
            return new ResponseEntity<>(nuevoIncendio, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incendio> getIncendioById(@PathVariable Long id) {
        return incendioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}