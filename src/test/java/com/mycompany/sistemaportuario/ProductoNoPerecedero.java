/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.sistemaportuario;



public class ProductoNoPerecedero extends Producto {
    private final double tarifaNoPerecedero = 1000;

    public ProductoNoPerecedero(String nombre, double peso) {
        super(nombre, 1000, peso);
    }

    @Override
    public double calcularValorProducto() { return peso * tarifaNoPerecedero; }

    @Override
    public String getTipo() { return "No Perecedero"; }
}
