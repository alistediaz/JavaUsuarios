package com.mario.usuarios.service;

import com.mario.usuarios.classes.ErrorStruct;
import com.mario.usuarios.exceptions.ValidacionException;
import com.mario.usuarios.model.Usuario;
import com.mario.usuarios.repository.UsuarioRepository;
import com.mario.usuarios.utils.JwtTokenUtil;
import com.mario.usuarios.utils.ValidaEmailPassword;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    UsuarioRepository usuarioRepository;
    @Autowired
    private Environment env;
    @Autowired
    JwtTokenUtil jwtTokenUtil;
    public UsuarioService(){}

    private  boolean existeEmail(String email){
        return usuarioRepository.findByEmail(email).isPresent();
    }

    public Usuario persisteUsuario(Usuario usuario) throws ValidacionException {
        List<ErrorStruct> errores = new ArrayList<>(ValidaEmailPassword.validaEmailPassword(usuario,  env.getProperty("password.regex")));

        if(existeEmail(usuario.getEmail())) {
            ErrorStruct error = new ErrorStruct(3, "Email ya existe: " + usuario.getEmail());
            errores.add(error);
        }

        if (!errores.isEmpty()) {
            throw new ValidacionException(errores);
        }

        usuario.setCreated(new Date());
        usuario.setModified(new Date());
        usuario.setLastLogin(new Date());
        usuario.setActive(true);
        usuario.setToken(jwtTokenUtil.generateToken(UsuarioDetailsImpl.build(usuario)));
        return  usuarioRepository.save(usuario);
    }
}
