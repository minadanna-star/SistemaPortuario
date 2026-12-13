/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author ADMIN
 */
public class VentanaInicio extends JFrame {
  



    private final SistemaPortuario sistema = new SistemaPortuario();
    private final JComboBox<String> cmbTipoCliente = new JComboBox<>(new String[]{"Normal", "Frecuente", "VIP"});
    private final JComboBox<String> cmbTipoProducto = new JComboBox<>(new String[]{"Perecedero", "No Perecedero"});
    private final DefaultTableModel modelo;

    public VentanaInicio() {
        this.modelo = new DefaultTableModel(new String[]{
            "Identificación", "Cliente", "Tipo cliente", "Origen", "Destino", "Distancia (km)",
            "Tipo producto", "Peso (kg)", "Contenedor", "Costo base", "Costo total"}, 0) {
                @Override
                public boolean isCellEditable(int r, int c) { return false; }
            };
        setTitle("LogiPorTura S.A. - Sistema Portuario");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        Color fondo = new Color(230, 240, 250);
        Color azul = new Color(30, 80, 140);

        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBackground(fondo);
        raiz.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Sistema de Gestión Portuaria", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(azul);

        JPanel seleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        seleccion.setBackground(Color.WHITE);
        seleccion.setBorder(BorderFactory.createTitledBorder("Nuevo envío"));
        JButton btnNuevo = boton("Nuevo envío", azul);
        JButton btnSalir = boton("Salir", new Color(200, 60, 60));
        seleccion.add(new JLabel("Tipo cliente:"));
        seleccion.add(cmbTipoCliente);
        seleccion.add(new JLabel("Tipo producto:"));
        seleccion.add(cmbTipoProducto);
        seleccion.add(btnNuevo);
        seleccion.add(btnSalir);

        JPanel arriba = new JPanel(new BorderLayout(10, 10));
        arriba.setOpaque(false);
        arriba.add(titulo, BorderLayout.NORTH);
        arriba.add(seleccion, BorderLayout.CENTER);

        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setBackground(azul);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Envíos registrados"));

        raiz.add(arriba, BorderLayout.NORTH);
        raiz.add(scroll, BorderLayout.CENTER);
        setContentPane(raiz);

        btnNuevo.addActionListener(e -> abrirFormulario());
        btnSalir.addActionListener(e -> System.exit(0));

        setSize(1100, 600);
        setLocationRelativeTo(null);
    }

    private void abrirFormulario() {
        String tipoCliente = cmbTipoCliente.getSelectedItem().toString();
        String tipoProducto = cmbTipoProducto.getSelectedItem().toString();
        FormularioEnvio formulario = new FormularioEnvio(this, sistema, tipoCliente, tipoProducto);
        formulario.setVisible(true); // espera hasta que se cierre
        actualizarTabla();
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        for (Envio e : sistema.getHistorial()) {
            modelo.addRow(new Object[]{
                e.getCliente().getIdentificacion(),
                e.getCliente().getNombre(),
                e.getCliente().getTipoCliente(),
                e.getCiudadOrigen(),
                e.getCiudadDestino(),
                String.format("%.2f", e.getDistancia()),
                e.getProducto().getTipo(),
                String.format("%.2f", e.getProducto().getPeso()),
                e.getContenedor().getDescripcion(),
                String.format("$%,.2f", e.getCostoBase()),
                String.format("$%,.2f", e.getCostoTotal())
            });
        }
    }

    static JButton boton(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return b;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new VentanaInicio().setVisible(true));
    }
}
 

