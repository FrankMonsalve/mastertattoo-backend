package com.mastertattoo3.mastertattoo3.services;

import com.mastertattoo3.mastertattoo3.model.Cliente;
import com.mastertattoo3.mastertattoo3.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteServiceImpl implements ClienteService {  // <--- nombre corregido

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public Cliente newCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Iterable<Cliente> getAll() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente modifyCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Boolean deleteCliente(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Cliente login(String email, String password) {
        return clienteRepository.findByEmailAndPassword(email, password);
    }
}

