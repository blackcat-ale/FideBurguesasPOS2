package com.mycompany.fideburguesaspos2.modelo;

public class ArchivoFactura {

    private String nombreArchivo;

    public ArchivoFactura() {
    }

    public ArchivoFactura(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void generarFactura(Factura factura) {

        // Aquí se implementará la generación del archivo
        // en un próximo avance del proyecto.

        System.out.println("Factura preparada para exportación.");

    }
}
