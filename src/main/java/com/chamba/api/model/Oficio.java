package com.chamba.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data // Si usas Lombok, esto genera los getters y setters automáticamente
@Entity
@Table(name = "oficios")
public class Oficio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_oficio;

    @Column(name = "nombre_oficio", unique = true, nullable = false, length = 50)
    private String nombreOficio;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "icono_url")
    private String iconoUrl;
}