package com.chamba.api.controller;

import com.chamba.api.model.Oficio;
import com.chamba.api.model.Profesional;
import com.chamba.api.repository.OficioRepository;
import com.chamba.api.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profesionales")
public class ProfesionalController {

    @Autowired
    private ProfesionalRepository profesionalRepository;

    @Autowired
    private OficioRepository oficioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private com.chamba.api.util.JwtUtil jwtUtil;

    @GetMapping
    public List<Profesional> obtenerTodos() {
        return profesionalRepository.findAll();
    }

    @PostMapping
    public Profesional registrarProfesional(@RequestBody Profesional nuevoProfesional) {
        return profesionalRepository.save(nuevoProfesional);
    }

    @PostMapping("/{idProfesional}/oficios/{idOficio}")
    public Profesional asignarOficio(
            @PathVariable Long idProfesional,
            @PathVariable Long idOficio) {

        Profesional profesional = profesionalRepository.findById(idProfesional).orElseThrow();
        Oficio oficio = oficioRepository.findById(idOficio).orElseThrow();
        profesional.getOficios().add(oficio);

        return profesionalRepository.save(profesional);
    }

    @GetMapping("/buscar")
    public List<Profesional> buscarCercanos(
            @RequestParam Long idOficio,
            @RequestParam double latitud,
            @RequestParam double longitud,
            @RequestParam(defaultValue = "5.0") double radioKm) {

        return profesionalRepository.encontrarCercanosPorOficio(idOficio, latitud, longitud, radioKm);
    }

    // Endpoint para Iniciar Sesión (Ahora con seguridad Bcrypt y JWT)
    @PostMapping("/login")
    public ResponseEntity<?> loginProfesional(@RequestBody java.util.Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        Optional<Profesional> profesional = profesionalRepository.findByEmail(email);

        if (profesional.isPresent()) {
            if (passwordEncoder.matches(password, profesional.get().getPasswordHash())) {
                // 1. Si la contraseña es correcta, fabricamos el gafete (Token JWT)
                String token = jwtUtil.generarToken(email);

                // 2. Armamos un paquete con el token Y los datos del profesional
                java.util.Map<String, Object> respuesta = new java.util.HashMap<>();
                respuesta.put("token", token);
                respuesta.put("profesional", profesional.get());

                // 3. Entregamos el paquete completo
                return ResponseEntity.ok(respuesta);
            } else {
                return ResponseEntity.status(401).body("Contraseña incorrecta");
            }
        } else {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }
    } // <- Aquí termina perfectamente el método de Login

    // Un endpoint temporal para ayudarte a encriptar contraseñas en el navegador
    @GetMapping("/generar-hash")
    public String generarHash(@RequestParam String texto) {
        return passwordEncoder.encode(texto);
    }

} // <- Esta es la ÚLTIMA llave, la que cierra toda la clase