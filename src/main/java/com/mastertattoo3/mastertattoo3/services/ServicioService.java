package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.model.Servicio;

import java.util.List;
import java.util.Optional;

public interface ServicioService {
    List<Servicio> getAllServicios();
    Optional<Servicio> getServicioById(Long id);
    Servicio createServicio(Servicio servicio);
    Servicio updateServicio(Servicio servicio);
    void deleteServicio(Long id);
}
