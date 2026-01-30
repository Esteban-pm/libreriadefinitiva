package com.distribuida.service;

import com.distribuida.Service.ClienteServiceImpl;
import com.distribuida.dao.ClienteDAO;
import com.distribuida.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTestUnitaria {

    @Mock
    private ClienteDAO clienteDAO;

    @InjectMocks
    private ClienteServiceImpl clienteService;
//
    private Cliente Cliente;

    @BeforeEach
    public void setup(){
        Cliente = new Cliente();
        Cliente.setIdCliente(1);
        Cliente.setCedula("1728437862");
        Cliente.setNombre("Melany");
        Cliente.setApellido("Ayala");
        Cliente.setDireccion("Av. tu casa");
        Cliente.setTelefono("0984605405");
        Cliente.setCorreo("melany@correo.com");
    }

    @Test
    public void findAll(){
        when(clienteDAO.findAll()).thenReturn(List.of(Cliente));
        List<Cliente> clientes = clienteService.findAll();

        assertNotNull(clientes);
        assertEquals(1, clientes.size());
        verify(clienteDAO, times(1)).findAll();
    }

    @Test
    public void testfindOne(){
        when(clienteDAO.findById(1)).thenReturn(Optional.ofNullable(Cliente));
        Optional<Cliente> Cliente = clienteService.findOne(1);

        assertNotNull(Cliente);
        assertEquals("Melany", Cliente.orElse(null).getNombre());
    }

    @Test
    public void testFindOneNoExitente(){
        when(clienteDAO.findById(2)).thenReturn(null);
        Optional<Cliente> Cliente = clienteService.findOne(2);
        assertNull(Cliente);
    }

    @Test
    public void testSave(){
        when(clienteDAO.save(Cliente)).thenReturn(Cliente);
        Cliente clienteGuardado = clienteService.save(Cliente);

        assertNotNull(clienteGuardado);
        assertEquals("Melany", clienteGuardado.getNombre());
    }

    @Test
    public void testUpdateExistente(){
        Cliente clienteActualizado = new Cliente();
        clienteActualizado.setCedula("1713690400");
        clienteActualizado.setNombre("Monica");
        clienteActualizado.setApellido("Patricia");
        clienteActualizado.setDireccion("su casa");
        clienteActualizado.setTelefono("0983111862");
        clienteActualizado.setCorreo("Monica@correo.com");

        when(clienteDAO.findById(1)).thenReturn(Optional.ofNullable(Cliente));
        when(clienteDAO.save(any())).thenReturn(clienteActualizado);

        Cliente clienteResultado = clienteService.update(1, clienteActualizado);

        assertNotNull(clienteResultado);
        assertEquals("Monica", clienteResultado.getNombre());
        verify(clienteDAO, times(1)).save(Cliente);
    }

    @Test
    public void testUpdateNoExistente(){
        Cliente clienteNuevo = new Cliente();
        when(clienteDAO.findById(999)).thenReturn(null);
        Cliente resultado = clienteService.update(999, clienteNuevo);

        assertNull(resultado);
        verify(clienteDAO, never()).save(any());
    }

    @Test
    public void testDeleteExistente(){
        when(clienteDAO.existsById(1)).thenReturn(true);
        clienteService.delete(1);
        verify(clienteDAO).deleteById(1);
    }

    @Test
    public void testDeleteNoExistente(){
        when(clienteDAO.existsById(999)).thenReturn(false);
        clienteService.delete(999);
        verify(clienteDAO, never()).deleteById(anyInt());
    }

}
