package com.example;
import java.time.LocalDate;

public class Reparacion {
    public String pieza;
    public String descripcion;
    public double costo;
    public LocalDate fecha;


    public Reparacion(String pieza, String descripcion, double costo, LocalDate fecha) {
        this.pieza = pieza;
        this.descripcion = descripcion;
        this.costo = costo;
        this.fecha = fecha;
    }

   

}
