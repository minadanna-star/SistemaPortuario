/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class ContenedorNormal extends Contenedor  {


    private final double ancho;
    private final String material;

    public ContenedorNormal(double ancho, String material) {
        super("Normal");
        this.ancho = ancho;
        this.material = material;
    }

    @Override
    public double calcularRecargoContenedor(double costoBase, double distancia) {
        return costoBase * porcentajePorDistancia(distancia);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " - Ancho: " + ancho + " m, Material: " + material;
    }
}
