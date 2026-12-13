/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;





public abstract class Envio {

    protected Cliente cliente;
    protected Producto producto;
    protected Contenedor contenedor;
    protected String ciudadOrigen;
    protected String ciudadDestino;
    protected double distancia;
    protected double costoBase;
    protected double costoTotal;

    public Envio(Cliente cliente, Producto producto, String ciudadOrigen,
                 String ciudadDestino, double distancia) {
        this.cliente = cliente;
        this.producto = producto;
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.distancia = distancia;
    }

   
    public abstract double calcularCostoBase();

    public abstract void asignarContenedor();

    public double calcularCostoTotal() {
        double recargo = contenedor.calcularRecargoContenedor(costoBase, distancia);
        double subtotal = costoBase + recargo;
        double descuento = subtotal * cliente.obtenerDescuento();
        costoTotal = subtotal - descuento;
        return costoTotal;
    }

  
    public void procesar() {
        asignarContenedor();
        costoBase = calcularCostoBase();
        calcularCostoTotal();
    }

   
    public void mostrarInformacion() {
        cliente.mostrarDatos();
        System.out.println("Ciudad de origen:           " + ciudadOrigen);
        System.out.println("Ciudad de destino:          " + ciudadDestino);
        System.out.printf("Distancia:                  %.2f km%n", distancia);
        System.out.println("Tipo de producto:           " + producto.getTipo()
                + " (" + producto.getNombre() + ")");
        System.out.printf("Peso:                       %.2f kg%n", producto.getPeso());
        System.out.println("Contenedor asignado:        " + contenedor.getDescripcion());
        System.out.printf("Costo base:                 $%,.2f%n", costoBase);
        System.out.printf("Costo total del envío:      $%,.2f%n", costoTotal);
    }

    public double getCostoBase() { return costoBase; }
    public Cliente getCliente() { return cliente; }    public Producto getProducto() { return producto; }
    public String getCiudadOrigen() { return ciudadOrigen; }
    public String getCiudadDestino() { return ciudadDestino; }
    public double getDistancia() { return distancia; }
    public double getCostoTotal() { return costoTotal; }
    public Contenedor getContenedor() { return contenedor; }
}

   


  
