package com.banco.apibanco.dto;

import com.banco.apibanco.entity.Direccion;

public record DatosRegistroCliente(String nombre, String email, String telefono, String dni, Direccion direccion, Double saldoInicial) {}

