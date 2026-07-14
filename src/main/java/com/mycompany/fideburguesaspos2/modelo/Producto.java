package com.mycompany.fideburguesaspos2.modelo;

public class Producto extends ItemVenta {

    private String categoria;
    private boolean disponible;

    public Producto() {
    }

    public Producto(int id, String nombre, double precio,
                    String categoria, boolean disponible) {

        super(id, nombre, precio);

        this.categoria = categoria;
        this.disponible = disponible;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void actualizarPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public double calcularPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", categoria='" + categoria + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}