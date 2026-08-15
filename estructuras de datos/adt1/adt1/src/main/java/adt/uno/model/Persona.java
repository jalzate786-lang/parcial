package adt.uno.model;

public class Persona {
    private String nombre;
    private String documento;

    public Persona(String nombre, String documento) throws Exception {

      try {
          if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Parametro nombre invalido:" + (nombre == null ? "null" : "\"" + nombre + "\""));
        }
      } catch (Exception e) {
        throw new RuntimeException("Error al crear Persona: " + e.getMessage());
      }

        this.nombre = nombre;
        this.documento = documento;
    }
}
