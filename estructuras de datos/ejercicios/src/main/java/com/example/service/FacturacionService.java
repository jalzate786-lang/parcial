package com.example.service;

import com.example.Reparacion;
import com.example.Vehiculo;
import java.time.LocalDate;

public class FacturacionService {

    // Método que usa Streams para calcular el total
    public double calcularTotalDiario(Vehiculo vehiculo) {
        // Accedemos a la lista reparacionesDiaria de la clase Vehiculo[cite: 5]
        return vehiculo.reparacionesDiaria.stream()
            // Filtramos comparando la fecha de la reparación con la fecha actual[cite: 3]
            .filter(r -> r.fecha.equals(LocalDate.now()))
            // Extraemos el costo de cada reparación[cite: 3]
            .mapToDouble(r -> r.costo)
            .sum();
    }

    // Método para imprimir la factura detallada
    public void imprimirFactura(Vehiculo vehiculo, String nombreCliente) {
        double total = calcularTotalDiario(vehiculo);
        LocalDate hoy = LocalDate.now();

        System.out.println("\n=========================================");
        System.out.println("           FACTURA DE REPARACIÓN         ");
        System.out.println("=========================================");
        System.out.println("Fecha: " + hoy);
        System.out.println("Cliente: " + nombreCliente);
        // Accedemos directamente a los atributos marca, modelo y placa del vehículo[cite: 5]
        System.out.println("Vehículo: " + vehiculo.marca + " " + vehiculo.modelo + " (Placa: " + vehiculo.placa + ")");
        System.out.println("-----------------------------------------");
        System.out.println("Detalle de reparaciones de hoy:");

        boolean tieneReparaciones = false;
        
        // Iteramos sobre las reparaciones diarias para detallarlas[cite: 5]
        for (Reparacion r : vehiculo.reparacionesDiaria) {
            if (r.fecha.equals(hoy)) {
                // Imprimimos la pieza, descripción y costo[cite: 3]
                System.out.println("- " + r.pieza + " (" + r.descripcion + "): $" + r.costo);
                tieneReparaciones = true;
            }
        }

        if (!tieneReparaciones) {
            System.out.println("No hay reparaciones registradas el día de hoy.");
        }

        System.out.println("-----------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("=========================================\n");
    }
   
}