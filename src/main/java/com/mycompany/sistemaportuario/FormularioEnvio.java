/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaportuario;
import java.awt.*;
import javax.swing.*;
import javax.swing.JDialog;

/**
 *
 * @author ADMIN
 */
public class FormularioEnvio extends JDialog {
   
    private final SistemaPortuario sistema;
    private final String tipoCliente;
    private final boolean perecedero;

    private final JTextField txtIdentificacion = new JTextField(15);
    private final JTextField txtNombreCliente = new JTextField(15);
    private final JTextField txtOrigen = new JTextField(15);
    private final JTextField txtDestino = new JTextField(15);
    private final JTextField txtDistancia = new JTextField(15);
    private final JTextField txtNombreProducto = new JTextField(15);
    private final JTextField txtPeso = new JTextField(15);
    private final JTextField txtExtra1 = new JTextField(15); // temperatura o ancho
    private final JTextField txtExtra2 = new JTextField(15); // refrigerante o material

    public FormularioEnvio(JFrame padre, SistemaPortuario sistema, String tipoCliente, String tipoProducto) {
        super(padre, "Registrar envío - " + tipoProducto, true);
        this.sistema = sistema;
        this.tipoCliente = tipoCliente;
        this.perecedero = tipoProducto.equals("Perecedero");

        JPanel campos = new JPanel(new GridBagLayout());
        campos.setBackground(Color.WHITE);
        campos.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.anchor = GridBagConstraints.WEST;

        JLabel info = new JLabel("Cliente " + tipoCliente + "  |  Producto " + tipoProducto);
        info.setFont(new Font("Segoe UI", Font.BOLD, 14));
        info.setForeground(new Color(30, 80, 140));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        campos.add(info, g);
        g.gridwidth = 1;

        int fila = 1;
        fila = agregar(campos, g, fila, "Identificación:", txtIdentificacion);
        fila = agregar(campos, g, fila, "Nombre cliente:", txtNombreCliente);
        fila = agregar(campos, g, fila, "Ciudad origen:", txtOrigen);
        fila = agregar(campos, g, fila, "Ciudad destino:", txtDestino);
        fila = agregar(campos, g, fila, "Distancia (km):", txtDistancia);
        fila = agregar(campos, g, fila, "Nombre producto:", txtNombreProducto);
        fila = agregar(campos, g, fila, "Peso (kg):", txtPeso);
        if (perecedero) {
            fila = agregar(campos, g, fila, "Temperatura (°C):", txtExtra1);
            agregar(campos, g, fila, "Refrigerante:", txtExtra2);
        } else {
            fila = agregar(campos, g, fila, "Ancho (m):", txtExtra1);
            agregar(campos, g, fila, "Material:", txtExtra2);
        }

        JButton btnRegistrar = VentanaInicio.boton("Registrar", new Color(40, 160, 90));
        JButton btnLimpiar = VentanaInicio.boton("Limpiar", new Color(120, 120, 120));
        JButton btnSalir = VentanaInicio.boton("Salir", new Color(200, 60, 60));
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        botones.setBackground(new Color(230, 240, 250));
        botones.add(btnRegistrar);
        botones.add(btnLimpiar);
        botones.add(btnSalir);

        btnRegistrar.addActionListener(e -> registrar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnSalir.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(campos, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(padre);
    }

    private int agregar(JPanel panel, GridBagConstraints g, int fila, String texto, JTextField campo) {
        g.gridx = 0; g.gridy = fila;
        panel.add(new JLabel(texto), g);
        g.gridx = 1;
        panel.add(campo, g);
        return fila + 1;
    }

    private double numero(JTextField campo) {
        return Double.parseDouble(campo.getText().trim().replace(",", "."));
    }

    private void registrar() {
        try {
            int id = Integer.parseInt(txtIdentificacion.getText().trim());
            String nombreCliente = txtNombreCliente.getText().trim();
            String origen = txtOrigen.getText().trim();
            String destino = txtDestino.getText().trim();
            double distancia = numero(txtDistancia);
            String nombreProducto = txtNombreProducto.getText().trim();
            double peso = numero(txtPeso);

            if (nombreCliente.isEmpty() || origen.isEmpty() || destino.isEmpty() || nombreProducto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.");
                return;
            }
            if (peso <= 0) {
                JOptionPane.showMessageDialog(this, "Error: peso inválido");
                return;
            }

            Cliente cliente = new Cliente(id, nombreCliente, tipoCliente);
            Envio envio;
            if (perecedero) {
                Producto producto = new ProductoPerecedero(nombreProducto, peso);
                envio = new EnvioPerecedero(cliente, producto, origen, destino,
                        distancia, numero(txtExtra1), txtExtra2.getText().trim());
            } else {
                Producto producto = new ProductoNoPerecedero(nombreProducto, peso);
                envio = new EnvioNoPerecedero(cliente, producto, origen, destino,
                        distancia, numero(txtExtra1), txtExtra2.getText().trim());
            }

            sistema.registrarEnvio(envio);
            JOptionPane.showMessageDialog(this,
                    "Envío registrado.\nContenedor: " + envio.getContenedor().getDescripcion()
                    + String.format("\nCosto base: $%,.2f", envio.getCostoBase())
                    + String.format("\nCosto total: $%,.2f", envio.getCostoTotal()));
            dispose(); // vuelve a la ventana principal con la tabla
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Revise los campos numéricos.");
        }
    }

    private void limpiar() {
        for (JTextField t : new JTextField[]{txtIdentificacion, txtNombreCliente, txtOrigen,
                txtDestino, txtDistancia, txtNombreProducto, txtPeso, txtExtra1, txtExtra2}) {
            t.setText("");
        }
        txtIdentificacion.requestFocus();
    }
}


