package com.distribuida.controller;

import com.distribuida.Service.ClienteService;
import com.distribuida.model.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")

public class ClienteController {
//8
    @Autowired
    private ClienteService clienteservice;

    @GetMapping
    public ResponseEntity<List<Cliente>> findAll(){
        List<Cliente> clientes = clienteservice.findAll();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> findOne(@PathVariable int id){
        Optional<Cliente> Cliente = clienteservice.findOne(id);
        if (Cliente == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Cliente.orElse(null));
    }

    @PostMapping
    public ResponseEntity<Cliente> save(@RequestBody Cliente Cliente){
        Cliente nuevoCliente = clienteservice.save(Cliente);
        return ResponseEntity.ok(nuevoCliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> update(@PathVariable int id, @RequestBody Cliente Cliente){
        Cliente clienteActualizado = clienteservice.update(id, Cliente);
        if (clienteActualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(clienteActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        clienteservice.delete(id);
        return ResponseEntity.noContent().build();
    }

}
