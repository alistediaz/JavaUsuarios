package com.mario.usuarios.controller;

import com.mario.usuarios.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mario.usuarios.classes.ErrorList;
import com.mario.usuarios.exceptions.ValidacionException;
import com.mario.usuarios.model.Usuario;

@RestController
public class RegistroController {
	@Autowired
	private UsuarioService usuarioService;
	
    @PostMapping("/registro")
    public Usuario registroUsuario(@RequestBody Usuario usuario) throws ValidacionException {
		return usuarioService.persisteUsuario(usuario);
    }
    
	@ExceptionHandler(ValidacionException.class)
	public @ResponseBody ErrorList handleValidacionException(Exception ex){
		ErrorList error = new ErrorList();
		error.setErrorList(((ValidacionException)ex).getError());
		return error;
	}
}
