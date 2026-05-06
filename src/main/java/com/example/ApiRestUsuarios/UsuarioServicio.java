package com.example.ApiRestUsuarios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class UsuarioServicio {

	private final Map<UUID, UsuarioDto> usuarios = new HashMap<>();

	public List<UsuarioDto> obtenerTodos() {
		return usuarios.keySet().stream()
				.map(usuarios::get)
				.toList();
	}

	public UsuarioDto obtenerPorId(final UUID id) {
		return usuarios.get(id);
	}

	public UsuarioDto crear(final UsuarioDto usuario) {
		final UUID id = UUID.randomUUID();
		// create a new UsuarioDto that includes the generated id
		final UsuarioDto created = new UsuarioDto(id, usuario.nombre());
		usuarios.put(id, created);
		return created;
	}


	public void eliminar(UUID id) {
		usuarios.remove(id);
	}

}
