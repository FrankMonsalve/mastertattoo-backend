//implementacion crud
package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.model.Artista;
import com.mastertattoo3.mastertattoo3.repository.ArtistaRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ArtistaServiceImpl implements ArtistaService {
    
    @Autowired
    private ArtistaRepository artistaRepository;

    @Override
    public Artista newArtista(Artista newArtista) {
        return artistaRepository.save(newArtista);
    }

    @Override
    public Iterable<Artista> getAll() {
        return artistaRepository.findAll();
    }

    @Override
    public Artista modifyArtista(Artista artista) {
        return artistaRepository.save(artista);
    }

    @Override
    public Boolean deleteArtista(Long id_artista) {
        if (artistaRepository.existsById(id_artista)) {
            artistaRepository.deleteById(id_artista);
            return true;
        }
        return false;
    }

    @Override
    public Artista obtenerPorId(Long id) {
        return artistaRepository.findById(id).orElse(null);
    }
    
    @Override
    public Artista login(String email, String password) {
    return artistaRepository.findByEmailAndPassword(email, password);
}

}
