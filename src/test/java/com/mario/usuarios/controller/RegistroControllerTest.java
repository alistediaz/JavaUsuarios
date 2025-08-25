package com.mario.usuarios.controller;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mario.usuarios.service.UsuarioService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.junit4.SpringRunner;
import com.mario.usuarios.exceptions.ValidacionException;
import com.mario.usuarios.model.*;
import com.mario.usuarios.repository.UsuarioRepository;
import com.mario.usuarios.utils.JwtTokenUtil;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class RegistroControllerTest {

    @InjectMocks
    private RegistroController registroController;
    @Mock
    private UsuarioService usuarioService;
    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private Environment env;

    @Mock
    private JwtTokenUtil jwtTokenUtil;

    @Test
    public void testRegistroWithoutPhones() throws ValidacionException {
    	Usuario usuario = new Usuario("testUser","test@user.com", "L2asfx7k",  null);
         
        when(usuarioRepository.findByEmail("test@user.com")).thenReturn(Optional.empty());
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        when(jwtTokenUtil.generateToken(any())).thenReturn("testToken");
        when(env.getProperty("password.regex")).thenReturn("^(?=.*[A-Z])(?!.*[A-Z].*[A-Z])(?=.*\\d.*\\d)(?!.*\\d.*\\d.*\\d)(?!.*[^a-zA-Z0-9]).{8,12}$");
    
        Usuario responseRegistro = registroController.registroUsuario(usuario);
        verify(usuarioRepository, times(1)).save(usuario);

        assertEquals("testToken", responseRegistro.getToken());

    }
    @Test
    public void testRegistroWithPhones() throws ValidacionException {
        List<Phone> phones = new ArrayList<>();
        phones.add(new Phone(87650009,7, "25"));
        phones.add(new Phone(87650019,6, "24"));
        Usuario usuario = new Usuario("testUser","test@user.com", "L2asfx7k",  phones);

        when(usuarioRepository.findByEmail("test@user.com")).thenReturn(Optional.empty());
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        when(jwtTokenUtil.generateToken(any())).thenReturn("testToken");
        when(env.getProperty("password.regex")).thenReturn("^(?=.*[A-Z])(?!.*[A-Z].*[A-Z])(?=.*\\d.*\\d)(?!.*\\d.*\\d.*\\d)(?!.*[^a-zA-Z0-9]).{8,12}$");

        Usuario responseRegistro = registroController.registroUsuario(usuario);
        verify(usuarioRepository, times(1)).save(usuario);

        assertEquals("testToken", responseRegistro.getToken());

    }
    @Test
    public void testRegistroWithExistingEmail() throws ValidacionException {
        Usuario usuario = new Usuario();
        usuario.setEmail("test@user.com");

        Optional<Usuario> usuarioEmailExistente = Optional.of(new Usuario());
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(usuarioEmailExistente);

        Assertions.assertThrows(ValidacionException.class, () -> registroController.registroUsuario(usuario));
    }
    @Test
    public void testPasswordNotMatchesRegEx() throws ValidacionException {
        Usuario usuario = new Usuario("testUser","test@user.com", "123",  null);

        when(usuarioRepository.findByEmail("test@user.com")).thenReturn(Optional.empty());
        when(usuarioRepository.save(usuario)).thenReturn(usuario);
        when(jwtTokenUtil.generateToken(any())).thenReturn("testToken");
        when(env.getProperty("password.regex")).thenReturn("^(?=.*[A-Z])(?!.*[A-Z].*[A-Z])(?=.*\\d.*\\d)(?!.*\\d.*\\d.*\\d)(?!.*[^a-zA-Z0-9]).{8,12}$");

        Assertions.assertThrows(ValidacionException.class, () -> registroController.registroUsuario(usuario));
    }
}