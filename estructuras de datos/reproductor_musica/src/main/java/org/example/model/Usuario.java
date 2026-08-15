package org.example.model;
import java.util.UUID;


public class Usuario {
    private UUID id;
    private String nombre;
    private String descripcion;
    private String generoMusicalFav;

    public Usuario(UUID id, String nombre, String descripcion, String generoMusicalFav) {
        this.id = id;
        this.nombre = nombre.toLowerCase();
        this.descripcion = descripcion;
        this.generoMusicalFav = generoMusicalFav;
    }

    public UUID getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getGeneroMusicalFav() {
        return generoMusicalFav;
    }



    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion ='" + descripcion + '\'' +
                ", generoMusicalFav ='" + generoMusicalFav + '\'' +
                '}';
    }
}
