package com.mastertattoo3.mastertattoo3.repository;

import com.mastertattoo3.mastertattoo3.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    // Puedes añadir métodos personalizados aquí si lo necesitas
}
