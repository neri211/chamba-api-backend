package com.chamba.api.controller;

// ¡Aquí están todos los imports mágicos que faltaban!
import com.chamba.api.dto.LoginRequest; // <-- Aquí llamamos a tu carpeta dto
import com.chamba.api.model.Profesional;
import com.chamba.api.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private ProfesionalRepository profesionalRepository;

    @PostMapping("/login/profesional")
    public ResponseEntity<?> loginProfesional(@RequestBody LoginRequest request) {

        // 1. Buscamos si existe alguien con ese correo
        Optional<Profesional> profesionalOpt = profesionalRepository.findByEmail(request.getEmail());

        if (profesionalOpt.isPresent()) {
            Profesional profesional = profesionalOpt.get();

            // 2. Comparamos la contraseña
            if (profesional.getPasswordHash().equals(request.getPassword())) {
                // ¡Éxito! Devolvemos los datos del profesional
                return ResponseEntity.ok(profesional);
            } else {
                // Contraseña incorrecta
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña incorrecta");
            }
        } else {
            // No existe el correo
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado");
        }
    }
}