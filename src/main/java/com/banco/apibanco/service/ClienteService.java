package com.banco.apibanco.service;

import com.banco.apibanco.dto.DatosActualizarCliente;
import com.banco.apibanco.dto.DatosCliente;
import com.banco.apibanco.dto.DatosRegistroCliente;
import com.banco.apibanco.entity.Cliente;
import com.banco.apibanco.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public DatosCliente registrar(DatosRegistroCliente datos) {
        Cliente cliente = new Cliente();
        cliente.setNombre(datos.nombre());
        cliente.setEmail(datos.email());
        cliente.setTelefono(datos.telefono());
        cliente.setDni(datos.dni());
        cliente.setDireccion(datos.direccion());
        cliente.setSaldoInicial(datos.saldoInicial());
        repository.save(cliente);
        return new DatosCliente(cliente.getId(), cliente.getNombre(), cliente.getEmail(), cliente.getTelefono(), cliente.getDni(), cliente.getDireccion(), cliente.getSaldoInicial());
    }

    public Page<DatosCliente> listar(Pageable paginacion) {
        return repository.findAll(paginacion).map(c -> new DatosCliente(c.getId(), c.getNombre(), c.getEmail(), c.getTelefono(), c.getDni(), c.getDireccion(), c.getSaldoInicial()));
    }

    public DatosCliente actualizar(DatosActualizarCliente datos) {
        Cliente cliente = repository.getReferenceById(datos.id());
        if (datos.nombre() != null) cliente.setNombre(datos.nombre());
        if (datos.email() != null) cliente.setEmail(datos.email());
        if (datos.telefono() != null) cliente.setTelefono(datos.telefono());
        if (datos.direccion() != null) cliente.setDireccion(datos.direccion());
        return new DatosCliente(cliente.getId(), cliente.getNombre(), cliente.getEmail(), cliente.getTelefono(), cliente.getDni(), cliente.getDireccion(), cliente.getSaldoInicial());
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}