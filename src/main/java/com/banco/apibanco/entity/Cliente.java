package com.banco.apibanco.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "Email inválido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    @Pattern(regexp = "\\d{8}", message = "DNI debe tener 8 dígitos")
    @NotBlank(message = "El DNI es obligatorio")
    @Column(unique = true)
    private String dni;

    @Embedded
    private Direccion direccion;

    private Double saldoInicial = 0.0; // Opcional, como base para cuentas

	public void setNombre(String nombre2) {
		// TODO Auto-generated method stub
		
	}

	public void setEmail(String email2) {
		// TODO Auto-generated method stub
		
	}

	public void setTelefono(String telefono2) {
		// TODO Auto-generated method stub
		
	}

	public void setDni(String dni2) {
		// TODO Auto-generated method stub
		
	}

	public void setDireccion(Direccion direccion2) {
		// TODO Auto-generated method stub
		
	}

	public void setSaldoInicial(Double saldoInicial) {
		// TODO Auto-generated method stub
		
	}

	public String getDni() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getTelefono() {
		// TODO Auto-generated method stub
		return null;
	}

	public Direccion getDireccion() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getEmail() {
		return null;
	}

	public Double getSaldoInicial() {
		// TODO Auto-generated method stub
		return null;
	}

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}
}