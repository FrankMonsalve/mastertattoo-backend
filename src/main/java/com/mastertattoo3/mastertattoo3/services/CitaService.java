package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.dto.CitaRequest;
import com.mastertattoo3.mastertattoo3.model.Cita;

import java.util.List;
import java.util.Optional;

public interface CitaService {

    List<Cita> getAllCitas();

    Optional<Cita> getCitaById(Long id);

    Cita createCitaFromDto(CitaRequest request);

    Cita updateCitaFromDto(Long id, CitaRequest request);

    void deleteCita(Long id);
}
