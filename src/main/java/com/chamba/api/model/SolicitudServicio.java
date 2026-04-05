package com.chamba.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "solicitudes_servicio")
public class SolicitudServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_solicitud;

    // Relación con el Cliente que pide la ayuda
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    // Relación con el Profesional que hará el trabajo
    @ManyToOne
    @JoinColumn(name = "id_profesional")
    private Profesional profesional;

    // Relación con el Oficio (De qué trata la chamba)
    @ManyToOne
    @JoinColumn(name = "id_oficio", nullable = false)
    private Oficio oficio;

    // Estado inicial por defecto
    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";

    @Column(name = "descripcion_problema", columnDefinition = "TEXT", nullable = false)
    private String descripcionProblema;

    // Ubicación exacta donde es la emergencia
    @Column(name = "latitud_servicio", precision = 10, scale = 8, nullable = false)
    private BigDecimal latitudServicio;

    @Column(name = "longitud_servicio", precision = 11, scale = 8, nullable = false)
    private BigDecimal longitudServicio;

    @Column(name = "precio_final", precision = 10, scale = 2)
    private BigDecimal precioFinal;

    @Column(name = "fecha_solicitud", updatable = false)
    private LocalDateTime fechaSolicitud;

    @Column(name = "fecha_finalizacion")
    private LocalDateTime fechaFinalizacion;

    @PrePersist
    protected void onCreate() {
        fechaSolicitud = LocalDateTime.now();
    }
}