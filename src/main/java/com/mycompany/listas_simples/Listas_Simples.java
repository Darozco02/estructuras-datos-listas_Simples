package com.mycompany.listas_simples;

/**
 *
 * @author orozc
 */
public class Listas_Simples {

    public static void main(String[] args) {
        ListaSimple miLista = new ListaSimple();
        miLista.insertarOrdenado(new Contacto("Daniel", 7));
        miLista.insertarOrdenado(new Contacto("Max Verstappen", 33));
        miLista.insertarOrdenado(new Contacto("Lewis Hamilton", 44));
        miLista.insertarOrdenado(new Contacto("Charles Leclerc", 16));
        miLista.insertarOrdenado(new Contacto("Fernando Alonso", 14));
        miLista.mostrarContactos();
        miLista.eliminarNodo("Daniel");
        System.out.println("Luego de eliminar!");
        miLista.mostrarContactos();
    }
}
