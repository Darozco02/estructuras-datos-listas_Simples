package com.mycompany.listas_simples;

/**
 *
 * @author orozc
 */
public class Contacto {
    private String nombre;
    private int telefono; // Criterio de ordenamiento

    public Contacto(String nombre, int telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
    
    
    
}
