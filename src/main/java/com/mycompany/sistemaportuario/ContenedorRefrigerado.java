/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class ContenedorRefrigerado extends Contenedor {
  




    private final double temperatura;   
    private final String refrigerante;  

    public ContenedorRefrigerado(double temperatura, String refrigerante) {
        super("Refrigerado");
        this.temperatura = temperatura;
        this.refrigerante = refrigerante;
    }

    /** Sobrescritura: recargo por distancia sobre el costo base. */
    @Override
    public double calcularRecargoContenedor(double costoBase, double distancia) {
        return costoBase * porcentajePorDistancia(distancia);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " - Temp. minima: " + temperatura
                + " °C, Refrigerante: " + refrigerante;
    }

    public double getTemperatura() { return temperatura; }
    public String getRefrigerante() { return refrigerante; }
}


