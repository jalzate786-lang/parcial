package org.example.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CancionMultiple {

    private String nombreTexto;

    public CancionMultiple(String nombreTexto) {
        this.nombreTexto = nombreTexto;

        // Se usa la variable nombreTexto en lugar de la ruta quemada
        try (BufferedReader br = new BufferedReader(new FileReader(nombreTexto))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] parte = linea.split(";");

                // Validación para evitar que falle si la línea tiene menos de 4 datos
                if (parte.length < 4) {
                    System.out.println("Línea ignorada por formato incorrecto: " + linea);
                    continue;
                }

                String nombreArtista = parte[0];
                String nombreCancion = parte[1];
                String duracion = parte[2];
                String urlYoutube = parte[3];

                Cancion cancion = new Cancion(nombreArtista, nombreCancion, duracion, urlYoutube);

                // CORRECCIÓN 1: Se llama al método estático desde la clase Cancion
                Cancion.agregarCancion(cancion);

                // CORRECCIÓN 2: Se accede a la variable estática desde la clase Cancion
                if (!Cancion.cancionesDisponibles.isEmpty()) {
                    Cancion elemento = Cancion.cancionesDisponibles.peek();
                }
            }

        } catch (IOException e) {
            System.out.println("Err or al leer el archivo: " + e.getMessage());
        }
    }
}
