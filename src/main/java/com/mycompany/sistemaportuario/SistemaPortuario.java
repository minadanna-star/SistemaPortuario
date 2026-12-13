/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemaportuario;


import java.util.ArrayList;
import java.util.List;



public class SistemaPortuario {

    private final List<Envio> historial;

    public SistemaPortuario() {
        historial = new ArrayList<>();
    }

    public void mostrarMenu() {
        System.out.println();
        System.out.println("===== LogiPorTura S.A. - Gestion Portuaria =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Consultar historial de asignaciones");
        System.out.println("3. Salir");
    }

    public void registrarEnvio(Envio envio) {
        envio.procesar();
        historial.add(envio);
        System.out.println("\nEnvio registrado correctamente:");
        envio.mostrarInformacion();
    }

    public void consultarHistorial() {
        System.out.println("\n--- Historial de asignaciones ---");
        if (historial.isEmpty()) {
            System.out.println("No hay envios registrados.");
            return;
        }
        int n = 1;
        for (Envio e : historial) { // cada e puede ser perecedero o no perecedero
            System.out.println("\nEnvio #" + n++);
            e.mostrarInformacion();
            System.out.println("------------------------------------------------");
        }
    }

    public List<Envio> getHistorial() {
        return historial;
    }
}


    

