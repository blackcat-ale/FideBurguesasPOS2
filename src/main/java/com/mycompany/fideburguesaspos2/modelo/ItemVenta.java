package com.mycompany.fideburguesaspos2.modelo;

public class ItemVenta {

    protected int id;
    protected String nombre;
    protected double precio;

    public ItemVenta() {
    }

    public ItemVenta(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double calcularPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " - ₡" + precio;
    }
}