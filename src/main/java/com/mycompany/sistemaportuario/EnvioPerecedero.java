/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

/**
 *
 * @author ADMIN
 */
public class EnvioPerecedero  extends Envio {


/**
 * Envío de producto perecedero: usa contenedor refrigerado.
 */

    private final double temperaturaMinima;
    private final String refrigerante;

    public EnvioPerecedero(Cliente cliente, Producto producto, String ciudadOrigen,
                           String ciudadDestino, double distancia,
                           double temperaturaMinima, String refrigerante) {
        super(cliente, producto, ciudadOrigen, ciudadDestino, distancia);
        this.temperaturaMinima = temperaturaMinima;
        this.refrigerante = refrigerante;
    }

    /** Sobrescritura: costo base = peso x 1500 (lo calcula el producto). */
    @Override
    public double calcularCostoBase() {
        return producto.calcularValorProducto();
    }

    /** Sobrescritura: asigna un contenedor refrigerado. */
    @Override
    public void asignarContenedor() {
        contenedor = new ContenedorRefrigerado(temperaturaMinima, refrigerante);
        contenedor.asignar();
    }
}
   

