package com.mastertattoo3.mastertattoo3.services;


import com.mastertattoo3.mastertattoo3.model.Servicio;
import com.mastertattoo3.mastertattoo3.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> getAllServicios() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<Servicio> getServicioById(Long id) {
        return servicioRepository.findById(id);
    }

    @Override
    public Servicio createServicio(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public Servicio updateServicio(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void deleteServicio(Long id) {
        servicioRepository.deleteById(id);
    }
}
