
package com.mastertattoo3.mastertattoo3.controller;

import com.mastertattoo3.mastertattoo3.model.Artista;
import com.mastertattoo3.mastertattoo3.services.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/artista")
@CrossOrigin("*")
public class ArtistaController {
    
    @Autowired
    private ArtistaService artistaService;
    
    @PostMapping("/nuevo") 
    public Artista newArtista(@RequestBody Artista newArtista){
        return this.artistaService.newArtista(newArtista);
    }
    
    @GetMapping("/mostrar")
    public Iterable<Artista> getAll(){
        return artistaService.getAll();
    }
    
    
    @PutMapping("/modificar")
    public Artista updateArtista(@RequestBody Artista artista) {
    return this.artistaService.modifyArtista(artista);
    }
   
    
    @DeleteMapping (value="/{id}")
    public Boolean deleteArtista(@PathVariable(value="id") Long id){
        return this.artistaService.deleteArtista(id);
        
    } 
    
    
  @PostMapping("/login")
public Artista login(@RequestBody Artista artista) {
    Artista encontrado = artistaService.login(artista.getEmail(), artista.getPassword());
    if (encontrado != null) {
        return encontrado;
    } else {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
    }
}
    
}
