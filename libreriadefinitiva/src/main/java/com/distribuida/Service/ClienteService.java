package com.distribuida.Service;

import com.distribuida.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {

    public List<Cliente> findAll();
    public Optional<Cliente> findOne(int id);
    public Cliente save(Cliente Cliente);
    public Cliente update(int id, Cliente Cliente);
    public void delete(int id);

}
