package org.example.model;

import java.util.*;

public class Campamento {
    protected Queue<Paciente> filaPaciente = new LinkedList<>();
    protected Stack<Integer> contenedorComida = new Stack<>();
    protected List<String> Inventario = new ArrayList<>();


    public Campamento(int cantidadRaciones, int cantidadMedicamentos) {
        ejecutarEventoAprovisionamiento(cantidadRaciones, cantidadMedicamentos);
    }

    public Queue<Paciente> getFilaPaciente() {
        return filaPaciente;
    }

    public Stack<Integer> getContenedorComida() {
        return contenedorComida;
    }

    public List<String> getInventario() {
        return Inventario;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Campamento that)) return false;
        return Objects.equals(filaPaciente, that.filaPaciente) &&
                Objects.equals(contenedorComida, that.contenedorComida) &&
                Objects.equals(Inventario, that.Inventario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(filaPaciente, contenedorComida, Inventario);
    }

    @Override
    public String toString() {
        return "Campamento{" +
                "filaPaciente=" + filaPaciente +
                ", contenedorComida=" + contenedorComida +
                ", Inventario=" + Inventario +
                '}';
    }


    public void ejecutarEventoAprovisionamiento(int cantidadRaciones, int cantidadMedicamentos) {
        Random random = new Random();

        // letras disponibles para los medicamentos
        String[] tiposMedicamentos = {"A", "B", "C"};

        try {


            // 1. Inyectar raciones aleatorias (0 o 1) en el Stack
            for (int i = 0; i < cantidadRaciones; i++) {
                // random.nextInt(2) genera un número entre 0 y 1
                int racionAleatoria = random.nextInt(2);
                contenedorComida.push(racionAleatoria);
            }
        }catch (NumberFormatException NFE) {

            System.out.println("Error: " + NFE);
        } catch (IndexOutOfBoundsException IOB) {

            System.out.println("error: " + IOB);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

       try {

           // 2. Inyectar letras de medicamentos aleatorios en la Lista
           for (int i = 0; i < cantidadMedicamentos; i++) {
               // Selecciona un índice aleatorio del arreglo de tipos de medicamentos
               int indexAleatorio = random.nextInt(tiposMedicamentos.length);
               String medicamentoAleatorio = tiposMedicamentos[indexAleatorio].trim();
               Inventario.add(medicamentoAleatorio);
           }
       }catch (IndexOutOfBoundsException IOB){
           System.out.println("error: " + IOB);
       }catch ( Exception e){
            System.out.println("Error: "+ e);
       }
    }


    public boolean validarMedicamentos(Paciente paciente, Campamento campamento) {
        // obtenemos la receta del paciente
        String receta = paciente.getRecetaMédica();

        //  creamos una copia temporal del inventario del campamento para no afectar el original
        List<String> inventarioTemporal = new ArrayList<>(campamento.getInventario());

        //  recorremos cada letra de la receta médica
        for (int i = 0; i < receta.length(); i++) {

            // extraemos cada letra del string de receta del paciente
            String medicinaRequerida = String.valueOf(receta.charAt(i));

            // intentamos remover la letra del inventario temporal ayudados
            // del metodo remove devuelve true si encontro y elimino el primer elemento de la lista
            // o devuelve 'false' si el elemento no existe en la lista.
            boolean teniaLaMedicina = inventarioTemporal.remove(medicinaRequerida);

            if (!teniaLaMedicina) {
                // faltó al menos una pastilla para cumplir la receta exacta, entonces retorna false
                return false;
            }
        }

        //  si el ciclo terminó sin retornar false, entonces quiere decir que la lista tiene tod
        // Como es una operación atómica exitosa, ahora sí actualizamos el inventario real.
        // Igualamos el inventario real a cómo quedó nuestro inventario temporal (ya con las medicinas descontadas)
        campamento.getInventario().clear();
        campamento.getInventario().addAll(inventarioTemporal);

        return true; // La validación fue un éxito
    }

    public boolean validarComida(Paciente paciente,Campamento campamento){
        //si paciente tiene igual preferencia que la racion que esta en el tope retorna true
        if (paciente.getPreferenciaRacion() == campamento.getContenedorComida().peek()){

            return true;
        }else{
            return false;
        }
    }
}