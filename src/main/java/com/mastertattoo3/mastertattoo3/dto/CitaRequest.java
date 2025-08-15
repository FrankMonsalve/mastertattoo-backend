package com.mastertattoo3.mastertattoo3.dto;

import com.mastertattoo3.mastertattoo3.model.Cita;
import lombok.Data;

import java.time.LocalDateTime;

@Data // Genera getters, setters y toString automáticamente con Lombok
public class CitaRequest {

    private Long clienteId; // Solo el ID del cliente
    private Long servicioId; // Solo el ID del servicio
    private LocalDateTime fechaHora; // Fecha y hora de la cita
    private Cita.EstadoCita estado; // Estado (PENDIENTE, CONFIRMADA, CANCELADA)
}
