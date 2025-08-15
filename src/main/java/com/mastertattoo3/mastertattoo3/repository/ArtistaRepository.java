
package com.mastertattoo3.mastertattoo3.repository;

import com.mastertattoo3.mastertattoo3.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository; 


public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    Artista findByEmailAndPassword(String email, String password); // login sencillo
}
