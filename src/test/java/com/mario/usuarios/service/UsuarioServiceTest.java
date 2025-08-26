package com.mario.usuarios.service;

import com.mario.usuarios.model.Usuario;
import com.mario.usuarios.repository.UsuarioRepository;
import com.mario.usuarios.utils.JwtTokenUtil;
import com.mario.usuarios.exceptions.ValidacionException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private JwtTokenUtil jwtTokenUtil;

    @Mock
    private org.springframework.core.env.Environment env;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(env.getProperty("password.regex")).thenReturn("^(?=.*[A-Z])(?!.*[A-Z].*[A-Z])(?=.*\\d.*\\d)(?!.*\\d.*\\d.*\\d)(?!.*[^a-zA-Z0-9]).{8,12}$");
        when(jwtTokenUtil.generateToken(any())).thenReturn("fakeToken");
    }

    @Test
    void persisteUsuario_debeGuardarUsuarioNuevo() throws ValidacionException {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setEmail("test@test.com");
        usuario.setName("Test User");
        usuario.setPassword("L2asfx7k");
        usuario.setPhones(Collections.emptyList());

        when(usuarioRepository.findByEmail("test@test.com")).thenReturn(Optional.empty());
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario u = invocation.getArgument(0);
            u.setId(1L); // Simular ID generado
            return u;
        });

        // Act
        Usuario resultado = usuarioService.persisteUsuario(usuario);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("test@test.com", resultado.getEmail());
        assertEquals("Test User", resultado.getName());
        assertTrue(resultado.isActive());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
        verify(jwtTokenUtil, times(1)).generateToken(any());
    }

    @Test
    void persisteUsuario_emailExistente_debeLanzarValidacionException() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setEmail("duplicado@test.com");
        when(usuarioRepository.findByEmail("duplicado@test.com"))
                .thenReturn(Optional.of(new Usuario()));

        // Act & Assert
        ValidacionException exception = assertThrows(ValidacionException.class, () -> usuarioService.persisteUsuario(usuario));
        assertTrue(exception.getError().stream().anyMatch(e -> e.getMensaje().contains("Email ya existe")));
    }
}