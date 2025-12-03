package com.banco.apibanco.controller;

import com.banco.apibanco.dto.DatosRegistroTransaccion;
import com.banco.apibanco.dto.DatosTransaccion;
import com.banco.apibanco.service.TransaccionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionService service;

    @PostMapping
    public ResponseEntity<DatosTransaccion> registrar(@RequestBody @Valid DatosRegistroTransaccion datos, UriComponentsBuilder uriBuilder) {
        DatosTransaccion transaccion = service.registrar(datos);
        URI url = uriBuilder.path("/transacciones/{id}").buildAndExpand(transaccion.id()).toUri();
        return ResponseEntity.created(url).body(transaccion);
    }

    @GetMapping("/cuenta/{cuentaId}")
    public ResponseEntity<List<DatosTransaccion>> listarPorCuenta(@PathVariable Long cuentaId) {
        return ResponseEntity.ok(service.listarPorCuenta(cuentaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}