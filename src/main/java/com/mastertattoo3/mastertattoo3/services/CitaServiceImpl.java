package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.dto.CitaRequest;
import com.mastertattoo3.mastertattoo3.model.Cita;
import com.mastertattoo3.mastertattoo3.model.Cliente;
import com.mastertattoo3.mastertattoo3.model.Servicio;
import com.mastertattoo3.mastertattoo3.repository.CitaRepository;
import com.mastertattoo3.mastertattoo3.repository.ClienteRepository;
import com.mastertattoo3.mastertattoo3.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Cita> getAllCitas() {
        return citaRepository.findAll();
    }

    @Override
    public Optional<Cita> getCitaById(Long id) {
        return citaRepository.findById(id);
    }

    @Override
    public Cita createCitaFromDto(CitaRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "❌ Cliente con ID " + request.getClienteId() + " no encontrado"
                ));

        Servicio servicio = servicioRepository.findById(request.getServicioId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "❌ Servicio con ID " + request.getServicioId() + " no encontrado"
                ));

        if (request.getFechaHora() == null) {
            throw new IllegalArgumentException("❌ La fecha y hora no pueden ser nulas");
        }
        if (request.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("❌ La fecha y hora de la cita deben ser futuras");
        }

        Cita cita = new Cita();
        cita.setCliente(cliente);
        cita.setServicio(servicio);
        cita.setFechaHora(request.getFechaHora());
        cita.setEstado(request.getEstado() != null ? request.getEstado() : Cita.EstadoCita.PENDIENTE);

        return citaRepository.save(cita);
    }

    @Override
    public Cita updateCitaFromDto(Long id, CitaRequest request) {
        Cita citaExistente = citaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "❌ Cita con ID " + id + " no encontrada"
                ));

        if (request.getClienteId() != null) {
            Cliente cliente = clienteRepository.findById(request.getClienteId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "❌ Cliente con ID " + request.getClienteId() + " no encontrado"
                    ));
            citaExistente.setCliente(cliente);
        }

        if (request.getServicioId() != null) {
            Servicio servicio = servicioRepository.findById(request.getServicioId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "❌ Servicio con ID " + request.getServicioId() + " no encontrado"
                    ));
            citaExistente.setServicio(servicio);
        }

        if (request.getFechaHora() != null) {
            if (request.getFechaHora().isBefore(LocalDateTime.now())) {
                throw new IllegalArgumentException("❌ La fecha y hora de la cita deben ser futuras");
            }
            citaExistente.setFechaHora(request.getFechaHora());
        }

        if (request.getEstado() != null) {
            citaExistente.setEstado(request.getEstado());
        }

        return citaRepository.save(citaExistente);
    }

    @Override
    public void deleteCita(Long id) {
        if (!citaRepository.existsById(id)) {
            throw new IllegalArgumentException("❌ La cita no existe con ID " + id);
        }
        citaRepository.deleteById(id);
    }
}
