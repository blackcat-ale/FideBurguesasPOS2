package com.mycompany.fideburguesaspos2.modelo;

import java.util.Date;

public class Factura {

    private int numeroFactura;
    private Date fecha;
    private Orden orden;
    private double subtotal;
    private double impuesto;
    private double total;

    // IVA del 13% (Costa Rica)
    private static final double IVA = 0.13;

    // Constructor vacío
    public Factura() {
        this.fecha = new Date();
    }

    // Constructor con parámetros
    public Factura(int numeroFactura, Orden orden) {
        this.numeroFactura = numeroFactura;
        this.fecha = new Date();
        this.orden = orden;
        calcularFactura();
    }

    // Calcula subtotal, impuesto y total
    public void calcularFactura() {

        if (orden != null) {

            subtotal = orden.getTotal();
            impuesto = subtotal * IVA;
            total = subtotal + impuesto;

        }
    }

    // Getters y Setters

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Orden getOrden() {
        return orden;
    }

    public void setOrden(Orden orden) {
        this.orden = orden;
        calcularFactura();
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {

        return "Factura{" +
                "numeroFactura=" + numeroFactura +
                ", fecha=" + fecha +
                ", subtotal=" + subtotal +
                ", impuesto=" + impuesto +
                ", total=" + total +
                '}';
    }

}
