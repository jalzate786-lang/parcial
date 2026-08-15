package org.example;

import org.example.model.Cancion;
import org.example.model.Usuario;

import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("todo va melo");
        Usuario usuario = new Usuario(UUID.randomUUID(),"johan","me gusta la fiesta","reggue");
        System.out.println(usuario);
        Cancion cancion = new Cancion("mora","tuyo","2:00","url");
        System.out.print(cancion);
        cancion.agregarCancion(cancion);


    }
}