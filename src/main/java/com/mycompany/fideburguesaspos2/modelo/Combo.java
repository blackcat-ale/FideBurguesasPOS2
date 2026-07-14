package com.mycompany.fideburguesaspos2.modelo;

import java.util.ArrayList;

public class Combo extends ItemVenta {

    private ArrayList<Producto> productos;

    public Combo() {
        super();
        productos = new ArrayList<>();
    }

    public Combo(int id, String nombre, double precio) {
        super(id, nombre, precio);
        productos = new ArrayList<>();
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }

    @Override
    public double calcularPrecio() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.getPrecio();
        }

        return total;
    }

    @Override
    public String toString() {
        return "Combo{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", productos=" + productos +
                '}';
    }
}