package com.mycompany.fideburguesaspos2.controlador;

import com.mycompany.fideburguesaspos2.excepciones.PasswordIncorrectoException;
import com.mycompany.fideburguesaspos2.excepciones.UsuarioNoExisteException;
import com.mycompany.fideburguesaspos2.modelo.ListaUsuarios;
import com.mycompany.fideburguesaspos2.modelo.Usuario;

public class ControladorLogin {

    public void validarUsuario(String usuario, String contrasena)
            throws UsuarioNoExisteException, PasswordIncorrectoException {

        Usuario u = ListaUsuarios.validarUsuario(usuario, contrasena);

        if (u == null) {
            throw new UsuarioNoExisteException("Usuario o contraseña incorrectos.");
        }

    }

}