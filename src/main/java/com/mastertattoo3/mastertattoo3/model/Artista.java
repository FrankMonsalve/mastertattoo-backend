package com.mastertattoo3.mastertattoo3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Entity
@Data
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 🔥 Esto permite que el ID se genere automáticamente
    @Column (name = "Id artista")
    private Long id_artista;

    @Column (name = "Nombres", nullable=false, length=30)
    private String nombre;

    @Column (nullable = false)
    private String apellido;

    @Column (unique = true, nullable=false)
    private String email;
    
    @Column(nullable = false, length=10)
    private String password;


    //public void setNombre() {
    //    throw new UnsupportedOperationException("Not supported yet."); // Generated from //nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    //}
}
