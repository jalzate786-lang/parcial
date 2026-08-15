package org.example.model;

import java.util.Objects;

public class Paciente {
    private int cc;
    private int preferenciaRacion;
    private String recetaMedica = "";
    private int intentosRestantes = 3;

    public Paciente(
            int cc,
            int preferenciaRacion,
            String recetaMedica) {

        this.cc = cc;
        this.preferenciaRacion = preferenciaRacion;
        this.recetaMedica =
                recetaMedica.toUpperCase().trim();
    }

    public int getCc() {
        return cc;
    }

    public int getPreferenciaRacion() {
        return preferenciaRacion;
    }

    public String getRecetaMedica() {
        return recetaMedica;
    }

    public int getIntentosRestantes() {
        return intentosRestantes;
    }

    public void reducirIntentos() {
        intentosRestantes--;
    }

    @Override
    public boolean equals(Object o) {

        if (!(o instanceof Paciente paciente))
            return false;

        return cc == paciente.cc
                && preferenciaRacion
                == paciente.preferenciaRacion
                && Objects.equals(
                recetaMedica,
                paciente.recetaMedica
        );
    }

    @Override
    public int hashCode() {

        return Objects.hash(
                cc,
                preferenciaRacion,
                recetaMedica
        );
    }

    @Override
    public String toString() {

        return "Paciente{" +
                "cc=" + cc +
                ", preferenciaRacion="
                + preferenciaRacion +
                ", recetaMedica='"
                + recetaMedica + '\'' +
                ", intentosRestantes="
                + intentosRestantes +
                '}';
    }
}

