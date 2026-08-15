package org.example;

import org.example.model.Campamento;
import org.example.model.Paciente;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Campamento campamento1 = new Campamento(10,30);
        Campamento campamento2 = new Campamento(10,20);
        Campamento campamento3 = new Campamento(10,10);

        for (int i = 1; i <= 20; i++) {
            // Ejemplo: CC, preferencia (0 o 1), receta
            Paciente p = new Paciente(i, i % 2, "AAB");
            campamento1.getFilaPaciente().add(p);
        }

        List<Paciente> pacientesSanados = new ArrayList<>();
        List<Paciente> pacientesMuertos = new ArrayList<>();


        while (!campamento1.getFilaPaciente().isEmpty() ||
                !campamento2.getFilaPaciente().isEmpty() ||
                !campamento3.getFilaPaciente().isEmpty()){

            ciclo(campamento1,campamento2,pacientesSanados,pacientesMuertos);
            ciclo(campamento2,campamento3,pacientesSanados,pacientesMuertos);
            ciclo(campamento3,campamento1,pacientesSanados,pacientesMuertos);

        }

        System.out.println("pacientes sanados " + pacientesSanados.size());
        System.out.println("pacientes muertos " + pacientesMuertos.size());





    }


    public static void ciclo(Campamento campamentoActual, Campamento campamentoSiguiente, List<Paciente> sanados, List<Paciente> muertos) {

        int vuelta = 0;
        int tamanoFila = campamentoActual.getFilaPaciente().size();

        while (!campamentoActual.getFilaPaciente().isEmpty() && !campamentoActual.getContenedorComida().isEmpty()) {

            Paciente pacienteFrente = campamentoActual.getFilaPaciente().peek();
            assert pacienteFrente != null;

            boolean sano = campamentoActual.validarMedicamentos(pacienteFrente, campamentoActual);
            boolean lleno = campamentoActual.validarComida(pacienteFrente, campamentoActual);

            if (lleno && sano) {
                // Éxito: Se sana el paciente
                campamentoActual.getFilaPaciente().poll();
                campamentoActual.getContenedorComida().pop();
                sanados.add(pacienteFrente);

            } else if (!sano) {
                // Traslado por escasez: Faltan medicinas
                campamentoActual.getFilaPaciente().poll();
                pacienteFrente.reducirIntentos();

                // Solo lo mandamos al siguiente campamento si no ha fallecido
                if (pacienteFrente.intentosRestantes > 0) {
                    campamentoSiguiente.getFilaPaciente().add(pacienteFrente);
                }else{
                    muertos.add(pacienteFrente);
                }

            } else {
                // Espera: Tiene medicinas pero NO le gusta la comida (!lleno)
                // Se saca del frente y se manda al final de su misma fila
                campamentoActual.getFilaPaciente().poll();
                campamentoActual.getFilaPaciente().add(pacienteFrente);
            }



            vuelta++;
            // Si ya dimos una vuelta completa a todos los pacientes y nadie quiso comer, hay bloqueo
            if (vuelta > tamanoFila) {
                break;
            }

        }
    }

}