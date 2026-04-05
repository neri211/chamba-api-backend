package com.chamba.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_cliente;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(unique = true, nullable = false, length = 20)
    private String telefono;

    @Column(unique = true, nullable = false, length = 100)
    private String email;

    // Nota: Más adelante en el proyecto encriptaremos esta contraseña
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;

    // Este método se ejecuta automáticamente justo antes de guardar en la BD
    @PrePersist
    protected void onCreate() {
        fechaRegistro = LocalDateTime.now();
    }
}