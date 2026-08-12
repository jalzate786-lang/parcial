package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Queue<Integer> personas = new LinkedList<>();
        personas.add(1);
        personas.add(0);
        personas.add(1);
        personas.add(0);
        personas.add(1);

        Stack<Integer> comidas = new Stack<>();;
        comidas.add(1);
        comidas.add(0);
        comidas.add(1);
        comidas.add(1);
        comidas.add(1);

    Main prueba = new Main();
        prueba.metodo(personas,comidas);

        }

    int contadorCiclos = 0;

    public void metodo (Queue<Integer> personas , Stack<Integer> comidas) {
        while (personas.size() != 0 && comidas.size() != 0) {

            if (personas.peek().equals(comidas.peek())) {
                personas.poll();
                comidas.pop();
                contadorCiclos = 0;

            } else {
                personas.poll();
                personas.add(personas.peek());
                contadorCiclos++;
            }


            if (contadorCiclos > personas.size()) {
                System.out.println("hay un bloqueo, quedaron " + personas.size() + " atrapadas sin comer");
                break;

            }
        }
    }










//        while (personas.size() != 0 && comidas.size() != 0){
//
//        if (personas.peek().equals(comidas.peek()))
//        {
//            personas.poll();
//            comidas.pop();
//            contadorCiclos = 0;
//
//        }else{
//            personas.poll();
//            personas.add(personas.peek());
//            contadorCiclos ++;
//        }



//        if (contadorCiclos > personas.size()) {
//            System.out.println("hay un bloqueo");
//            break;
//
//        }
//    }

}









//necesitamos hacer un codigo, no son clases solo es en el main, son refugiados enumerados en 0 y 1 y la comida
//tambien es enumerada de 0 a 1, lo haremos con 4 comidas y cuatro personas, tienen que coincidir, si no la comida se
//queda igual, y la persona va al final de la fila, sacandolo y volviendolo a meter, si coinciden 1 = 1  0 = 0


//entonces la primera es una cola, ya que son personas y van de a una 1-> 0-> 1-> 0
//la comida tiene que ser una pila 1/0/1/0
// SON IGUALES SACAMOS LOS DOS -> QUEDA 3 Y 3

//no coinciden = sacamos 1 de personas y lo volvemos a meter (remove and add)
//el unico ciclo que necesitamos

//CONTADOR CANTIDAD DE PERSONAS, CADA QUE SACAMOS UNA, CONTADOR DISMINUYE


