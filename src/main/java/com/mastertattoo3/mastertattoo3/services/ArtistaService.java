
package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.model.Artista;


public interface ArtistaService {
    Artista newArtista (Artista newArtista);
    Iterable<Artista> getAll(); //esto busca todo en la consulta en la entidad seria como un select*
    Artista modifyArtista (Artista artista);  //modificacion o actualizacion de registro
    Boolean deleteArtista (Long id_artista);        

    public Artista obtenerPorId(Long id);
    Artista login(String email, String password);

}
