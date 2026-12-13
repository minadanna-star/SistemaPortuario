/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class ProductoNoPerecedero extends Producto{



    private double tarifaNoPerecedero = 1000;

    public ProductoNoPerecedero(String nombre, double peso) {
        super(nombre, 1000, peso);
    }

    @Override
    public double calcularValorProducto() { return peso * tarifaNoPerecedero; }

    @Override
    public String getTipo() { return "No Perecedero"; }
}


