package com.mastertattoo3.mastertattoo3.controller;

import com.mastertattoo3.mastertattoo3.model.Cliente;
import com.mastertattoo3.mastertattoo3.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/cliente")
@CrossOrigin("*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping("/nuevo")
    public Cliente newCliente(@RequestBody Cliente cliente) {
        return clienteService.newCliente(cliente);
    }

    @PostMapping("/login")
    public Cliente login(@RequestBody Cliente cliente) {
        Cliente encontrado = clienteService.login(cliente.getEmail(), cliente.getPassword());
        if (encontrado != null) {
            return encontrado;
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }
    }

    @GetMapping("/mostrar")
    public Iterable<Cliente> getAll() {
        return clienteService.getAll();
    }

    @PutMapping("/modificar")
    public Cliente updateCliente(@RequestBody Cliente cliente) {
        return clienteService.modifyCliente(cliente);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteCliente(@PathVariable Long id) {
        return clienteService.deleteCliente(id);
    }
}
