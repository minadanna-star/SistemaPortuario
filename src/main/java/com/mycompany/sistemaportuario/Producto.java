/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public  abstract class Producto {

    
    protected String nombre;
    protected double valorUnitario;
    protected double peso;

    public Producto(String nombre, double valorUnitario, double peso) {
        this.nombre = nombre;
        this.valorUnitario = valorUnitario;
        this.peso = peso;
    }

    public abstract double calcularValorProducto();
    public abstract String getTipo();

    public String getNombre() { return nombre; }
    public double getValorUnitario() { return valorUnitario; }
    public double getPeso() { return peso; }
}
