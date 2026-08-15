package com.example;

import java.util.ArrayList;

public abstract class Vehiculo {
    public String marca;
    public String modelo;
    public String placa;
    public ArrayList<Reparacion> reparacionesDiaria = new ArrayList<>();
    public ArrayList<Reparacion> HistorialReparaciones = new ArrayList<>();
    
    public Vehiculo(String marca, String modelo, String placa) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
    }

    public void AgregarReparacion(Reparacion reparacion) {
        reparacionesDiaria.add(reparacion);
    }

    public void AgregarHistorialReparacion(Reparacion reparacion) {
        HistorialReparaciones.add(reparacion);
    }

    public void MostrarHistorialRe(){
        System.out.println("Historial de reparaciones de la camioneta " + marca + " " + modelo + " con placa " + placa + ":");
        for(Reparacion reparacion : HistorialReparaciones) {
            System.out.println("Pieza: " + reparacion.pieza + ", Descripción: " + reparacion.descripcion + ", Costo: " + reparacion.costo + ", Fecha: " + reparacion.fecha);
        }
    }
   

}
