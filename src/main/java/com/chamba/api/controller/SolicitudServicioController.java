package com.chamba.api.controller;

import com.chamba.api.model.SolicitudServicio;
import com.chamba.api.repository.SolicitudServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudServicioController {

    @Autowired
    private SolicitudServicioRepository solicitudRepository;
    // <-- NUEVO: Traemos el megáfono de WebSockets
    @Autowired
    private SimpMessagingTemplate megafono;
    @GetMapping
    public List<SolicitudServicio> obtenerTodas() {
        return solicitudRepository.findAll();
    }

    // Endpoint para crear la solicitud (Pedir el servicio)
    @PostMapping
    public SolicitudServicio crearSolicitud(@RequestBody SolicitudServicio nuevaSolicitud) {
        return solicitudRepository.save(nuevaSolicitud);
    }
    // Endpoint para que el profesional acepte o finalice el trabajo
    // Ejemplo: /api/solicitudes/1/estado?nuevoEstado=ACEPTADO
    @PutMapping("/{id}/estado")
    public SolicitudServicio actualizarEstado(
            @PathVariable Long id,
            @RequestParam String nuevoEstado) {

        // 1. Buscamos la solicitud en la base de datos
        SolicitudServicio solicitud = solicitudRepository.findById(id).orElseThrow();

        // 2. Le cambiamos el estado
        solicitud.setEstado(nuevoEstado);

        // 3. Si el profesional dice que ya terminó, guardamos la hora exacta
        if (nuevoEstado.equals("FINALIZADO")) {
            solicitud.setFechaFinalizacion(java.time.LocalDateTime.now());
        }

        // 4. Guardamos los cambios
        return solicitudRepository.save(solicitud);
    }
    @GetMapping("/simular-cliente")
    public ResponseEntity<String> simularNuevaChamba() {
        // 1. Armamos el mensaje de alerta
        String alerta = "¡NUEVA CHAMBA DISPONIBLE!";

        // 2. Java usa el megáfono y grita el mensaje por el tubo "/topic/nuevas-chambas"
        megafono.convertAndSend("/topic/nuevas-chambas", alerta);

        return ResponseEntity.ok("¡Alerta disparada por WebSocket con éxito!");
    }
}