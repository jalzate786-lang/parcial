package org.example.model;

import java.util.*;

public class Campamento {
    protected Queue<Paciente> filaPaciente =
            new LinkedList<>();

    protected Stack<Integer> contenedorComida =
            new Stack<>();

    protected List<String> Inventario =
            new ArrayList<>();

    public Campamento(
            int cantidadRaciones,
            int cantidadMedicamentos) {

        ejecutarEventoAprovisionamiento(
                cantidadRaciones,
                cantidadMedicamentos
        );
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

        if (!(o instanceof Campamento that))
            return false;

        return Objects.equals(
                filaPaciente,
                that.filaPaciente
        )
                && Objects.equals(
                contenedorComida,
                that.contenedorComida
        )
                && Objects.equals(
                Inventario,
                that.Inventario
        );
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                filaPaciente,
                contenedorComida,
                Inventario
        );
    }

    @Override
    public String toString() {

        return "Campamento{" +
                "filaPaciente=" + filaPaciente +
                ", contenedorComida=" +
                contenedorComida +
                ", Inventario=" + Inventario +
                '}';
    }

    public void ejecutarEventoAprovisionamiento(
            int cantidadRaciones,
            int cantidadMedicamentos) {

        Random random = new Random();

        String[] tiposMedicamentos = {
                "A", "B", "C"
        };

        for (int i = 0;
             i < cantidadRaciones;
             i++) {

            int racionAleatoria =
                    random.nextInt(2);

            contenedorComida.push(
                    racionAleatoria
            );
        }

        for (int i = 0;
             i < cantidadMedicamentos;
             i++) {

            int indexAleatorio =
                    random.nextInt(
                            tiposMedicamentos.length
                    );

            Inventario.add(
                    tiposMedicamentos[indexAleatorio]
            );
        }
    }

    public boolean validarMedicamentos(
            Paciente paciente) {

        String receta =
                paciente.getRecetaMedica();

        List<String> inventarioTemporal =
                new ArrayList<>(Inventario);

        for (int i = 0;
             i < receta.length();
             i++) {

            String medicinaRequerida =
                    String.valueOf(
                            receta.charAt(i)
                    );

            boolean teniaLaMedicina =
                    inventarioTemporal.remove(
                            medicinaRequerida
                    );

            if (!teniaLaMedicina) {
                return false;
            }
        }

        Inventario.clear();
        Inventario.addAll(
                inventarioTemporal
        );

        return true;
    }

    public boolean validarComida(
            Paciente paciente) {

        if (contenedorComida.isEmpty()) {
            return false;
        }

        return paciente.getPreferenciaRacion()
                == contenedorComida.peek();
    }
}
