package com.example;

import java.util.ArrayList;

public class Taller {
    String sede;
    ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    int cantidadCeldasDisponibles;
    Reparacion reparacion;

    public Taller(String sede, int cantidadCeldasDisponibles) {
        this.sede = sede;
        this.cantidadCeldasDisponibles = cantidadCeldasDisponibles;
    }

    public void AgregarVehiculo(Vehiculo vehiculo) {
        if (cantidadCeldasDisponibles > 0) {
            vehiculos.add(vehiculo);
            cantidadCeldasDisponibles--;
        } else {
            System.out.println("No hay celdas disponibles en el taller.");
        }
    }

    public Vehiculo EncontrarVehiculo(String placa) {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.placa.equals(placa)) {               
                return vehiculo;
            }
        }
       return null;
    }

   
    
   
}
