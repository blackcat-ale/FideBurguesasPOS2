package com.mycompany.fideburguesaspos2.modelo;

import java.util.ArrayList;

public class ListaUsuarios {

    private static ArrayList<Usuario> usuarios = new ArrayList<>();

    public static void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public static Usuario validarUsuario(String usuario, String contrasena) {

        for (Usuario u : usuarios) {

            if (u.getUsuario().equals(usuario)
                    && u.getContrasena().equals(contrasena)) {

                return u;
            }

        }

        return null;
    }

    public static ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

}
