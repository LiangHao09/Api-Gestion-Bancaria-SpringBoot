package com.banco.apibanco.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Transaccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cuenta_origen_id")
    private Cuenta cuentaOrigen;

    @ManyToOne
    @JoinColumn(name = "cuenta_destino_id", nullable = true)
    private Cuenta cuentaDestino; // Opcional para retiros/depósitos

    @Positive(message = "Monto debe ser positivo")
    private Double monto;

    private LocalDateTime fecha = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private TipoTransaccion tipo;

    private String descripcion;

	public void setCuentaOrigen(Cuenta origen) {
		// TODO Auto-generated method stub
		
	}

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public int getTipo() {
		// TODO Auto-generated method stub
		return 0;
	}

	public Object getCuentaDestino() {
		// TODO Auto-generated method stub
		return null;
	}

	public double setMonto(Double monto2) {
		return monto2;
		// TODO Auto-generated method stub
		
	}

	public void setDescripcion(String descripcion2) {
		// TODO Auto-generated method stub
		
	}

	public void setCuentaDestino(Cuenta destino) {
		// TODO Auto-generated method stub
		
	}

	public void setTipo(Transaccion tipo2) {
		// TODO Auto-generated method stub
		
	}

	public Cuenta getCuentaOrigen() {
		// TODO Auto-generated method stub
		return null;
	}

	public LocalDateTime getFecha() {
		// TODO Auto-generated method stub
		return null;
	}

	public Double getMonto() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getDescripcion() {
		// TODO Auto-generated method stub
		return null;
	}

}
