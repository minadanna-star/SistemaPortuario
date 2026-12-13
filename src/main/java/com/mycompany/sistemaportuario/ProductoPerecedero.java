/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class ProductoPerecedero  extends Producto{
   

    private final double tarifaPerecedero = 1500;

    public ProductoPerecedero(String nombre, double peso) {
        super(nombre, 1500, peso);
    }

    @Override
    public double calcularValorProducto() { return peso * tarifaPerecedero; }

    @Override
    public String getTipo() { return "Perecedero"; }
}