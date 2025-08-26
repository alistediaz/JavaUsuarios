package com.mario.usuarios.controller;

import com.mario.usuarios.classes.ErrorStruct;
import com.mario.usuarios.exceptions.ValidacionException;
import com.mario.usuarios.model.Usuario;
import com.mario.usuarios.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RegistroControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private RegistroController registroController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(registroController).build();
    }

    @Test
    void testRegistroUsuarioExitoso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setName("Test User");
        usuario.setEmail("test@example.com");

        when(usuarioService.persisteUsuario(any(Usuario.class))).thenReturn(usuario);

        mockMvc.perform(post("/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Test User\",\"email\":\"test@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test User"))
                .andExpect(jsonPath("$.email").value("test@example.com"));

        verify(usuarioService, times(1)).persisteUsuario(any(Usuario.class));
    }

    @Test
    void testRegistroUsuarioConValidacionException() throws Exception {

        when(usuarioService.persisteUsuario(any(Usuario.class)))
                .thenThrow(new ValidacionException(List.of(new ErrorStruct(1, "Error de validación"))));

        mockMvc.perform(post("/registro")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"\",\"email\":\"invalid-email\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.errorList", hasSize(1)))
                .andExpect(jsonPath("$.errorList[0].mensaje").value("Error de validación"));

        verify(usuarioService, times(1)).persisteUsuario(any(Usuario.class));
    }
}