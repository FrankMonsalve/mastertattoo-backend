
package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.model.Cliente;

public interface ClienteService {
    Cliente newCliente(Cliente cliente);
    Iterable<Cliente> getAll();
    Cliente modifyCliente(Cliente cliente);
    Boolean deleteCliente(Long id);
    Cliente login(String email, String password);
}
