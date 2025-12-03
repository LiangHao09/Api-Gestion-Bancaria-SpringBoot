package com.banco.apibanco.service;

import com.banco.apibanco.dto.DatosActualizarCuenta;
import com.banco.apibanco.dto.DatosCuenta;
import com.banco.apibanco.dto.DatosRegistroCuenta;
import com.banco.apibanco.entity.Cliente;
import com.banco.apibanco.entity.Cuenta;
import com.banco.apibanco.repository.ClienteRepository;
import com.banco.apibanco.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    @Autowired
    private CuentaRepository repository;

    @Autowired
    private ClienteRepository clienteRepository;

    public DatosCuenta registrar(DatosRegistroCuenta datos) {
        Cliente cliente = clienteRepository.getReferenceById(datos.clienteId());
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(datos.numeroCuenta());
        cuenta.setTipo(datos.tipo());
        cuenta.setSaldo(datos.saldo());
        cuenta.setCliente(cliente);
        repository.save(cuenta);
        return new DatosCuenta(cuenta.getId(), cuenta.getNumeroCuenta(), cuenta.getTipo(), cuenta.getSaldo(), cuenta.getCliente().getId());
    }

    public List<DatosCuenta> listarPorCliente(Long clienteId) {
        return repository.findByClienteId(clienteId).stream()
                .map(c -> new DatosCuenta(c.getId(), c.getNumeroCuenta(), c.getTipo(), c.getSaldo(), c.getCliente().getId()))
                .toList();
    }

    public DatosCuenta actualizar(DatosActualizarCuenta datos) {
        Cuenta cuenta = repository.getReferenceById(datos.id());
        if (datos.saldo() != null) {
            if (datos.saldo() < 0) throw new RuntimeException("Saldo no puede ser negativo");
            cuenta.setSaldo(datos.saldo());
        }
        return new DatosCuenta(cuenta.getId(), cuenta.getNumeroCuenta(), cuenta.getTipo(), cuenta.getSaldo(), cuenta.getCliente().getId());
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}