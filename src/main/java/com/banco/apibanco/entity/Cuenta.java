package com.banco.apibanco.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Data
public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotNull(message = "Número de cuenta obligatorio")
    private String numeroCuenta;

    @Enumerated(EnumType.STRING)
    private TipoCuenta tipo;

    @PositiveOrZero(message = "Saldo no puede ser negativo")
    private Double saldo = 0.0;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

	public void setNumeroCuenta(String numeroCuenta2) {
		// TODO Auto-generated method stub
		
	}

	public void setTipo(Cuenta tipo2) {
		// TODO Auto-generated method stub
		
	}

	public void setSaldo(Double saldo2) {
		// TODO Auto-generated method stub
		
	}

	public void setCliente(Cliente cliente2) {
		// TODO Auto-generated method stub
		
	}

	public Cuenta getTipo() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getNumeroCuenta() {
		// TODO Auto-generated method stub
		return null;
	}

	public Cliente getCliente() {
		// TODO Auto-generated method stub
		return null;
	}

	public Double getSaldo() {
		// TODO Auto-generated method stub
		return null;
	}

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}
}

enum TipoCuenta {
    AHORROS, CORRIENTE
}