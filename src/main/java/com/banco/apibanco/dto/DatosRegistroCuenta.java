package com.banco.apibanco.dto;

import com.banco.apibanco.entity.Cuenta;

public record DatosRegistroCuenta(String numeroCuenta, Cuenta tipo, Double saldo, Long clienteId) {}