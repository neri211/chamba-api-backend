package com.chamba.api.repository;

import com.chamba.api.model.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfesionalRepository extends JpaRepository<Profesional, Long> {
    Optional<Profesional> findByEmail(String email);
    // Esta es la magia: Busca profesionales de un oficio específico dentro de un radio en kilómetros
    @Query(value = "SELECT p.* FROM profesionales p " +
            "JOIN profesional_oficio po ON p.id_profesional = po.id_profesional " +
            "WHERE po.id_oficio = :idOficio AND " +
            "(6371 * acos(cos(radians(:latCliente)) * cos(radians(p.latitud_actual)) * " +
            "cos(radians(p.longitud_actual) - radians(:lngCliente)) + " +
            "sin(radians(:latCliente)) * sin(radians(p.latitud_actual)))) <= :radioKm",
            nativeQuery = true)
    List<Profesional> encontrarCercanosPorOficio(
            @Param("idOficio") Long idOficio,
            @Param("latCliente") double latCliente,
            @Param("lngCliente") double lngCliente,
            @Param("radioKm") double radioKm
    );

}