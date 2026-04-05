package com.chamba.api.repository;

import com.chamba.api.model.Oficio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OficioRepository extends JpaRepository<Oficio, Long> {
    // Solo con extender JpaRepository, Spring Boot ya nos regala
    // los métodos save(), findAll(), findById(), deleteById(), etc.
}