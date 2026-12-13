/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class Cliente {
  



    private final int identificacion;
    private final String nombre;
    private final String tipoCliente;

    public Cliente(int identificacion, String nombre, String tipoCliente) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
    }

   
    
    public double obtenerDescuento() {
        if (tipoCliente.equalsIgnoreCase("VIP")) {
            return 0.10;
        } else if (tipoCliente.equalsIgnoreCase("Frecuente")) {
            return 0.05;
        }
        return 0.0;
    }

  
    public void mostrarDatos() {
        System.out.println("Identificacion del cliente: " + identificacion);
        System.out.println("Nombre del cliente:         " + nombre);
        System.out.println("Tipo de cliente:            " + tipoCliente);
    }

    public int getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public String getTipoCliente() { return tipoCliente; }
}


