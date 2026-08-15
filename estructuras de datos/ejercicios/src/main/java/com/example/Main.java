package com.example;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        System.out.println("██████████  ██          ██      ██  ██████████    ██████      ██████    ██      ██  ██████    ██████      ██████    \r\n" + //
                        "█ ████████  ██          ██      ██  █ ████████    ██████      ██████    ██      ██  ██  ██    ██████      ██████    \r\n" + //
                        "██          ██          █ ██  ██ █  ██          ██          ██      ██  █ ██    ██    ██    ██          ██      ██  \r\n" + //
                        "██          ██          █ ██  ██ █  ██          ██          ██      ██  █ ██    ██    ██    ██          ██      ██  \r\n" + //
                        "█ ██████    ██          ██  ██  ██  █ ██████    ██          █ ██████ █  ██  ██  ██    ██    ██          ██      ██  \r\n" + //
                        "█ ██████    ██          ██  ██  ██  █ ██████    ██          █ ██████ █  ██  ██  ██    ██    ██          ██      ██  \r\n" + //
                        "██          ██          ██      ██  ██          ██          ██      ██  ██    ██ █    ██    ██          ██      ██  \r\n" + //
                        "██          ██          ██      ██  ██          ██          ██      ██  ██    ██ █    ██    ██          ██      ██  \r\n" + //
                        "█ ████████  █ ████████  ██      ██  █ ████████    ██████    ██      ██  ██      ██  ██  ██    ██████      ██████    \r\n" + //
                        "██████████  ██████████  ██      ██  ██████████    ██████    ██      ██  ██      ██  ██████    ██████      ██████    ");



        System.out.println("Bienvenido al sistema de gestión de taller de reparación de vehículos.");
        
           String sede = JOptionPane.showInputDialog("Ingrese la sede del taller: ");
            boolean cantidadCeldasValida = false;
            int celdas = 0;
            
            while(cantidadCeldasValida == false){
                try{
                celdas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de celdas disponibles en el taller: "));
                if(celdas > 0){
                    cantidadCeldasValida = true;
                } else{
                    cantidadCeldasValida = false;
                }
                 }catch(NumberFormatException e){
                System.out.println("Error: " + "Debe ingresa un numero ej 1,2...");
                  }
            }    

            Taller taller = new Taller(sede, celdas);
       
        System.out.println("menú de opciones:");

        String opcion = JOptionPane.showInputDialog("Ingrese una opción: ");

       
        while(opcion != null && !opcion.equals("5")) {
        
        System.out.println("1. Agregar vehículo");
        System.out.println("2. Agregar reparación a un vehículo");
        System.out.println("3. Mostrar historial de reparaciones de un vehículo");
        System.out.println("4. imprimir factura de un vehículo");
        System.out.println("5. Salir del programa");
        
        switch(opcion){
            case "1":
                Camioneta camioneta = new Camioneta(JOptionPane.showInputDialog("Ingrese la marca de la camioneta: "), JOptionPane.showInputDialog("Ingrese el modelo de la camioneta: "), JOptionPane.showInputDialog("Ingrese la placa de la camioneta: "));
                taller.AgregarVehiculo(camioneta);
                break;
            case "2":
                
                String placa = JOptionPane.showInputDialog("Ingrese la placa del vehículo al que desea agregar la reparación: ");
                Vehiculo vehiculo = taller.EncontrarVehiculo(placa);
                    if (vehiculo == null) {
                        System.out.println("No se encontró un vehículo con la placa ingresada.");
                        break;
                    }else {
                            System.out.println("Vehículo encontrado: " + vehiculo.marca + " " + vehiculo.modelo + " con placa " + vehiculo.placa);
                        }


                    String pieza = JOptionPane.showInputDialog("Ingrese la pieza a reparar: ");
                    String descripcion = JOptionPane.showInputDialog("Ingrese la descripción de la reparación: ");
                    java.time.LocalDate fecha = java.time.LocalDate.now();
                    double costo = 0;
                    boolean costoValido = false;
                    while(costoValido == false){
                        try{
                            costo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el costo de la reparación: "));
                            if(costo > 0){
                                costoValido = true;
                            } else{
                                costoValido = false;
                            }
                        }catch(NumberFormatException e){
                            System.out.println("Error: " + "Debe ingresa un numero ej 1,2...");
                        }
                    }

                    Reparacion reparacion = new Reparacion(pieza, descripcion, costo, fecha);
                    vehiculo.AgregarReparacion(reparacion);
                    vehiculo.AgregarHistorialReparacion(reparacion);
                    break;
            case "3": 
                placa = JOptionPane.showInputDialog("Ingrese la placa del vehículo al que desea agregar la reparación: ");
                vehiculo = taller.EncontrarVehiculo(placa);
                    if (vehiculo == null) {
                        System.out.println("No se encontró un vehículo con la placa ingresada.");
                        break;
                    }else {
                        vehiculo.MostrarHistorialRe();
                    }
                break;
            case "4":
                break;
            case "5":
                System.out.println("Saliendo del programa...");
                break;
           
                default:
                System.out.println("Opción inválida. Por favor, ingrese una opción válida.");
                break;

               
        }

        opcion = JOptionPane.showInputDialog("Ingrese una opción: ");

    }


    } 
}