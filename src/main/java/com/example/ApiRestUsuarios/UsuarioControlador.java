package com.example.ApiRestUsuarios;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioControlador {

	private final UsuarioServicio usuarioServicio;

	@Autowired
	public UsuarioControlador(UsuarioServicio usuarioServicio) {
		this.usuarioServicio = usuarioServicio;
	}

	//@RequestMapping(value ="", method = RequestMethod.GET)
	@GetMapping
	public List<UsuarioDto> obtenerTodos(@RequestParam(required = false) String filtro) {
		return usuarioServicio.obtenerTodos();
	}

	@PostMapping
	public ResponseEntity<UsuarioDto> crear(@Valid @RequestBody UsuarioDto usuario) {
		UsuarioDto created = usuarioServicio.crear(usuario);
		URI location = URI.create(String.format("/usuarios/%s", created.id()));
		return ResponseEntity.created(location).body(created);
	}

	@GetMapping("/{usuarioId}")
	public UsuarioDto obtenerPorId(@PathVariable UUID usuarioId) {
		return usuarioServicio.obtenerPorId(usuarioId);
	}
}
