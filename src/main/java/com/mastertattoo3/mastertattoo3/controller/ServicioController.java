package com.mastertattoo3.mastertattoo3.controller;

import com.mastertattoo3.mastertattoo3.model.Servicio;
import com.mastertattoo3.mastertattoo3.services.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/servicios")
@CrossOrigin("*")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    public List<Servicio> getAll() {
        return servicioService.getAllServicios();
    }

    @GetMapping("/{id}")
    public Optional<Servicio> getById(@PathVariable Long id) {
        return servicioService.getServicioById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Servicio create(@RequestBody Servicio servicio) {
        return servicioService.createServicio(servicio);
    }

    @PutMapping("/{id}")
    public Servicio update(@PathVariable Long id, @RequestBody Servicio servicio) {
        servicio.setId(id);
        return servicioService.updateServicio(servicio);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        servicioService.deleteServicio(id);
    }
}
