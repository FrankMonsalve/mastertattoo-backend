package com.mastertattoo3.mastertattoo3.controller;

import com.mastertattoo3.mastertattoo3.dto.CitaRequest;
import com.mastertattoo3.mastertattoo3.model.Cita;
import com.mastertattoo3.mastertattoo3.services.CitaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
@CrossOrigin("*") // Permite solicitudes desde cualquier origen
public class CitaController {

    @Autowired
    private CitaServiceImpl citaService;

    // 📌 Obtener todas las citas
    @GetMapping
    public List<Cita> getAllCitas() {
        return citaService.getAllCitas();
    }

    // 📌 Obtener una cita por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cita> getCitaById(@PathVariable Long id) {
        return citaService.getCitaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 📌 Crear cita usando DTO
    @PostMapping
    public ResponseEntity<Cita> createCita(@RequestBody CitaRequest request) {
        try {
            Cita nuevaCita = citaService.createCitaFromDto(request);
            return ResponseEntity.status(201).body(nuevaCita); // 201 Created
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // 400 Bad Request
        }
    }

        // 📌 Actualizar cita usando DTO
    @PutMapping("/{id}")
    public ResponseEntity<Cita> updateCita(@PathVariable Long id, @RequestBody CitaRequest request) {
        try {
            Cita citaActualizada = citaService.updateCitaFromDto(id, request);
            return ResponseEntity.ok(citaActualizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    // 📌 Eliminar cita
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable Long id) {
        try {
            citaService.deleteCita(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
