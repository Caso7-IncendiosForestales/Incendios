package com.conaf.incendios.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incendios")
public class Incendio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ubicacion;

    @Column(nullable = false)
    private String gravedad; // EJEMPLO: BAJA, MEDIA, ALTA, CRÍTICA

    @Column(nullable = false)
    private String estado; // EJEMPLO: ACTIVO, CONTROLADO, EXTINGUIDO

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    // Constructor vacío requerido por JPA
    public Incendio() {}

    // Constructor sobrecargado para inicialización de datos
    public Incendio(String ubicacion, String gravedad, String estado, LocalDateTime fechaInicio) {
        this.ubicacion = ubicacion;
        this.gravedad = gravedad;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getGravedad() { return gravedad; }
    public void setGravedad(String gravedad) { this.gravedad = gravedad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
}