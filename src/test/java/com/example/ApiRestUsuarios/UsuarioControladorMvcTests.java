package com.example.ApiRestUsuarios;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

public class UsuarioControladorMvcTests {

    // Build MockMvc using standaloneSetup so tests don't require the full Spring context
    @Test
    void crearUsuario_deberiaDevolver201_location_y_body() throws Exception {
        UsuarioServicio servicio = new UsuarioServicio();
        UsuarioControlador controller = new UsuarioControlador(servicio);
        org.springframework.test.web.servlet.MockMvc mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(new ApiExceptionHandler())
                .build();

        String json = "{\"nombre\":\"Juan\"}";
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/usuarios/")))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    void crearUsuario_conNombreVacio_deberiaDevolver400_y_errores() throws Exception {
        UsuarioServicio servicio = new UsuarioServicio();
        UsuarioControlador controller = new UsuarioControlador(servicio);
        org.springframework.test.web.servlet.MockMvc mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(new ApiExceptionHandler())
                .build();

        String json = "{\"nombre\":\"\"}";
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors.nombre").exists());
    }

}
