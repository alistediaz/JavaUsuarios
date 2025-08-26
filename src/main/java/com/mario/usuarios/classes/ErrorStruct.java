package com.mario.usuarios.classes;

import java.time.LocalDateTime;

public class ErrorStruct {

	LocalDateTime timestamp;
	int codigo;
	String mensaje;
	
	public ErrorStruct() {
	}

	
	public ErrorStruct(int codigo, String mensaje) {
		this.timestamp = LocalDateTime.now();
		this.codigo = codigo;
		this.mensaje = mensaje;
	}


	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

}
