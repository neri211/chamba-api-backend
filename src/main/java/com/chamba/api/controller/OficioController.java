package com.chamba.api.controller;

import com.chamba.api.model.Oficio;
import com.chamba.api.repository.OficioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficios")
public class OficioController {

    @Autowired
    private OficioRepository oficioRepository;

    // Método GET para listar todos los oficios
    @GetMapping
    public List<Oficio> obtenerTodosLosOficios() {
        return oficioRepository.findAll();
    }

    // Método POST para registrar un nuevo oficio desde un panel de admin
    @PostMapping
    public Oficio crearOficio(@RequestBody Oficio nuevoOficio) {
        return oficioRepository.save(nuevoOficio);
    }
}