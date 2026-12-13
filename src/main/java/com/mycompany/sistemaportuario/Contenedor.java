/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public abstract class Contenedor {
   

    private static int contador = 0;

    protected String codigo;
    protected String tipo;

    public Contenedor(String tipo) {
        this.tipo = tipo;
    }

    public void asignar() {
        contador++;
        String prefijo = tipo.equals("Refrigerado") ? "REF" : "NOR";
        codigo = String.format("%s-%03d", prefijo, contador);
        System.out.println("Contenedor " + tipo + " asignado con código " + codigo);
    }

   
    public abstract double calcularRecargoContenedor(double costoBase, double distancia);


    protected double porcentajePorDistancia(double distancia) {
        if (distancia > 1000) {
            return 0.20;
        } else if (distancia > 500) {
            return 0.10;
        }
        return 0.0;
    }

   
    public String getDescripcion() {
        return tipo + " (" + codigo + ")";
    }

    public String getCodigo() { return codigo; }
    public String getTipo() { return tipo; }
}


