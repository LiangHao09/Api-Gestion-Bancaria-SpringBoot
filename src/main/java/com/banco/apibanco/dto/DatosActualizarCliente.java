package com.banco.apibanco.dto;

import com.banco.apibanco.entity.Direccion;

public record DatosActualizarCliente(Long id, String nombre, String email, String telefono, Direccion direccion) {}