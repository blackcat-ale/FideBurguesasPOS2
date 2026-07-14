package com.mycompany.fideburguesaspos2.modelo;

public class Cajero extends Usuario {
    private String codigoEmpleado;
    
    //Contructor vacío
    public Cajero(){
    }
    
    public Cajero(int idUsuario, String nombre, String usuario, String contrasena, String rol, String codigoEmpleado){
        
        super(idUsuario, nombre, usuario, contrasena, rol);
        
        this.codigoEmpleado = codigoEmpleado;
                
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }
    
    public void crearOrden(){
        System.out.println("Orden creada");
    }
    
    public void generarFactura(){
        System.out.println("Factura genrada correctamente.");
    }
    
    @Override
    public String toString(){
        return super.toString()+
        "\nCódigo de empleado: " + codigoEmpleado;
    }
    }


