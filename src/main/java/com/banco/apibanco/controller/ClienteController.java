package com.banco.apibanco.controller;

import com.banco.apibanco.dto.DatosActualizarCliente;
import com.banco.apibanco.dto.DatosCliente;
import com.banco.apibanco.dto.DatosRegistroCliente;
import com.banco.apibanco.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @PostMapping
    public ResponseEntity<DatosCliente> registrar(@RequestBody @Valid DatosRegistroCliente datos, UriComponentsBuilder uriBuilder) {
        DatosCliente cliente = service.registrar(datos);
        URI url = uriBuilder.path("/clientes/{id}").buildAndExpand(cliente.id()).toUri();
        return ResponseEntity.created(url).body(cliente);
    }

    @GetMapping
    public ResponseEntity<Page<DatosCliente>> listar(Pageable paginacion) {
        return ResponseEntity.ok(service.listar(paginacion));
    }

    @PutMapping
    public ResponseEntity<DatosCliente> actualizar(@RequestBody @Valid DatosActualizarCliente datos) {
        return ResponseEntity.ok(service.actualizar(datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}