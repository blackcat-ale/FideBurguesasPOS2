package com.mycompany.fideburguesaspos2.excepciones;

public class UsuarioNoExisteException extends Exception {

    public UsuarioNoExisteException(String mensaje) {
        super(mensaje);
    }

}