package tp10;

import java.util.ArrayList;

public class Contacto {
    private String nombre;
    private String telefonoFijo;
    private ArrayList<String> celulares;

    public Contacto(String nombre, String telefonoFijo) {
        this.nombre = nombre;
        this.telefonoFijo = telefonoFijo;
        celulares = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarCelular(String celular) {
        celulares.add(celular);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
               "\nTeléfono Fijo: " + telefonoFijo +
               "\nCelulares: " + celulares;
    }
}