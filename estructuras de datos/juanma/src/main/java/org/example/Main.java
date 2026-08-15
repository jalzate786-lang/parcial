package org.example;
import java.util.ArrayList;
import java.util.List;
import org.example.model.Campamento;
import org.example.model.Paciente;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {



        public class Main {


            public static void main(String[] args) {


                Campamento campamento1 = new Campamento(10, 30);
                Campamento campamento2 = new Campamento(10, 20);
                Campamento campamento3 = new Campamento(10, 10);


                for (int i = 1; i <= 20; i++) {


                    Paciente p = new Paciente(
                            i,
                            i % 2,
                            "AAB"
                    );


                    campamento1.getFilaPaciente().add(p);
                }


                List<Paciente> pacientesSanados = new ArrayList<>();
                List<Paciente> pacientesMuertos = new ArrayList<>();


                System.out.println("INVENTARIO INICIAL");
                System.out.println("Campamento 1: " + campamento1.getInventario());
                System.out.println("Campamento 2: " + campamento2.getInventario());
                System.out.println("Campamento 3: " + campamento3.getInventario());


                while (!campamento1.getFilaPaciente().isEmpty()
                        || !campamento2.getFilaPaciente().isEmpty()
                        || !campamento3.getFilaPaciente().isEmpty()) {


                    ciclo(
                            campamento1,
                            campamento2,
                            pacientesSanados,
                            pacientesMuertos
                    );


                    ciclo(
                            campamento2,
                            campamento3,
                            pacientesSanados,
                            pacientesMuertos
                    );


                    ciclo(
                            campamento3,
                            campamento1,
                            pacientesSanados,
                            pacientesMuertos
                    );
                }


                System.out.println("\nRESULTADOS FINALES");


                System.out.println(
                        "Pacientes sanados: "
}