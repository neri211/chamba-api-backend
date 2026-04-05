package com.chamba.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "profesionales")
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_profesional;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(unique = true, nullable = false, length = 20)
    private String telefono;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "foto_perfil_url")
    private String fotoPerfilUrl;

    // Por defecto, cuando se registran, no están verificados
    @Column(nullable = false)
    private Boolean verificado = false;

    // Todos empiezan con 5 estrellas
    @Column(name = "calificacion_promedio", precision = 3, scale = 2)
    private BigDecimal calificacionPromedio = new BigDecimal("5.00");

    // Coordenadas GPS (Latitud y Longitud)
    @Column(name = "latitud_actual", precision = 10, scale = 8)
    private BigDecimal latitudActual;

    @Column(name = "longitud_actual", precision = 11, scale = 8)
    private BigDecimal longitudActual;

    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    @PrePersist
    protected void onCreate() {
        fechaRegistro = LocalDateTime.now();
    }
    // Importa esto hasta arriba si no lo tienes: import java.util.List;

    @ManyToMany
    @JoinTable(
            name = "profesional_oficio", // El nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "id_profesional"),
            inverseJoinColumns = @JoinColumn(name = "id_oficio")
    )
    private List<Oficio> oficios;

}