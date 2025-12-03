package com.banco.apibanco.dto;

import com.banco.apibanco.entity.Transaccion;

import java.time.LocalDateTime;

public record DatosTransaccion(Long id, Long cuentaOrigenId, Long cuentaDestinoId, Double monto, LocalDateTime fecha, Transaccion tipo, String descripcion) {}