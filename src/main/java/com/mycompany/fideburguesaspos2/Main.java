package com.mycompany.fideburguesaspos2;

import com.mycompany.fideburguesaspos2.vistas.Login;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Login login = new Login();
                login.setLocationRelativeTo(null); // Centra la ventana
                login.setVisible(true);
            }
        });

    }
}