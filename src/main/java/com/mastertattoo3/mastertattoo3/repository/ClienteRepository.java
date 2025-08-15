package com.mastertattoo3.mastertattoo3.repository;

import com.mastertattoo3.mastertattoo3.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Cliente findByEmailAndPassword(String email, String password); // login sencillo
}
