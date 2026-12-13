/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class EnvioNoPerecedero extends Envio{
  

    private double ancho;
    private String material;

    public EnvioNoPerecedero(Cliente cliente, Producto producto, String ciudadOrigen,
                             String ciudadDestino, double distancia,
                             double ancho, String material) {
        super(cliente, producto, ciudadOrigen, ciudadDestino, distancia);
        this.ancho = ancho;
        this.material = material;
    }

    @Override
    public double calcularCostoBase() {
        return producto.calcularValorProducto();
    }

    @Override
    public void asignarContenedor() {
        contenedor = new ContenedorNormal(ancho, material);
        contenedor.asignar();
    }
}