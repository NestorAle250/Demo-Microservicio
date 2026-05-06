package com.example.ApiRestUsuarios;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record UsuarioDto(UUID id, @NotBlank String nombre) {

	@JsonCreator
	public UsuarioDto(@JsonProperty("id") UUID id,
					  @JsonProperty("nombre") @NotBlank String nombre) {
		this.id = id;
		this.nombre = nombre;
	}

}
