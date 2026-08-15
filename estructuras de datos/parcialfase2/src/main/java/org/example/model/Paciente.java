package org.example.model;

import java.util.List;
import java.util.Objects;

public class Paciente {
   private int cc;
   private   int preferenciaRacion;
   private String recetaMédica = "";
   public int intentosRestantes = 3;
   boolean estado = true;

    public Paciente(int cc, int preferenciaRacion, String recetaMédica) {
        this.cc = cc;
        this.preferenciaRacion = preferenciaRacion;
        this.recetaMédica = recetaMédica.toUpperCase().trim();

    }

    //creamos los metódos get de los atributos
    public int getCc() {
        return cc;
    }

    public int getPreferenciaRacion() {
        return preferenciaRacion;
    }

    public String getRecetaMédica() {
        return recetaMédica;
    }



    //creamos los metódos odt


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Paciente paciente)) return false;
        return cc == paciente.cc && preferenciaRacion == paciente.preferenciaRacion && Objects.equals(recetaMédica, paciente.recetaMédica);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cc, preferenciaRacion, recetaMédica);
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "cc=" + cc +
                ", preferenciaRacion=" + preferenciaRacion +
                ", recetaMédica='" + recetaMédica + '\'' +
                '}';
    }

    public void reducirIntentos (){


        intentosRestantes --;


    }


}
