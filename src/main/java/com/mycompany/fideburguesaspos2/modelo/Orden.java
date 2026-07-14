package com.mycompany.fideburguesaspos2.modelo;

import java.util.ArrayList;
import java.util.Date;

public class Orden {

    private int idOrden;
    private Date fecha;
    private String estado;
    private ArrayList<DetalleOrden> detalles;
    private double total;

    public Orden() {
        this.fecha = new Date();
        this.estado = "Pendiente";
        this.detalles = new ArrayList<>();
        this.total = 0;
    }

    public Orden(int idOrden) {
        this.idOrden = idOrden;
        this.fecha = new Date();
        this.estado = "Pendiente";
        this.detalles = new ArrayList<>();
        this.total = 0;
    }

    public void agregarDetalle(DetalleOrden detalle) {
        detalles.add(detalle);
        calcularTotal();
    }

    public void eliminarDetalle(DetalleOrden detalle) {
        detalles.remove(detalle);
        calcularTotal();
    }

    public void calcularTotal() {
        total = 0;

        for (DetalleOrden detalle : detalles) {
            total += detalle.getSubtotal();
        }
    }

    public void cambiarEstado(String estado) {
        this.estado = estado;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<DetalleOrden> getDetalles() {
        return detalles;
    }

    public void setDetalles(ArrayList<DetalleOrden> detalles) {
        this.detalles = detalles;
        calcularTotal();
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Orden{" +
                "idOrden=" + idOrden +
                ", fecha=" + fecha +
                ", estado='" + estado + '\'' +
                ", total=" + total +
                '}';
    }
}