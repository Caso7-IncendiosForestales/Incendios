package com.conaf.incendios.repository;

import com.conaf.incendios.model.Incendio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncendioRepository extends JpaRepository<Incendio, Long> {
    // Hereda todos los métodos CRUD básicos (save, findAll, findById, delete)
}