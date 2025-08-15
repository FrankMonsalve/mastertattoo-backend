package com.mastertattoo3.mastertattoo3.repository;

import com.mastertattoo3.mastertattoo3.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
    // Aquí puedes agregar consultas personalizadas si las necesitas más adelante
}