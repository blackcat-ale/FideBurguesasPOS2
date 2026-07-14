package com.mycompany.fideburguesaspos2.modelo;

public class DetalleOrden {

    private ItemVenta item;
    private int cantidad;
    private double subtotal;

    public DetalleOrden() {
    }

    public DetalleOrden(ItemVenta item, int cantidad) {
        this.item = item;
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public ItemVenta getItem() {
        return item;
    }

    public void setItem(ItemVenta item) {
        this.item = item;
        calcularSubtotal();
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void calcularSubtotal() {
        if (item != null) {
            subtotal = item.calcularPrecio() * cantidad;
        } else {
            subtotal = 0;
        }
    }

    @Override
    public String toString() {
        return "DetalleOrden{" +
                "item=" + item +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                '}';
    }
}