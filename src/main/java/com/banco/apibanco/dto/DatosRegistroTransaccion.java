package com.banco.apibanco.dto;

import com.banco.apibanco.entity.Transaccion;

import java.time.LocalDateTime;

public record DatosRegistroTransaccion(Long cuentaOrigenId, Long cuentaDestinoId, Double monto, Transaccion tipo, String descripcion) {}