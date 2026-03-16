package com.mycompany.listas_simples;

/**
 *
 * @author orozc
 */
public class ListaSimple {
    private Nodo cabeza;

    // Constructor Vacio
    public ListaSimple() {
    }

    // Getter y Setter
    public Nodo getCabeza() {
        return cabeza;
    }

    public void setCabeza(Nodo cabeza) {
        this.cabeza = cabeza;
    }
    
    // Metodo para insertar datos de manera ordenada segun yo lo indique.
    public void insertarOrdenado(Contacto dato){
        Nodo nuevoNodo = new Nodo(dato); // Crear el nodo (la caja)
        // Caso 1. Cuando la lista esta vacia.
        if (this.getCabeza() == null){
            // Esto hace que si la cabeza esta vacia el nuevo nodo le cae encima.
            cabeza = nuevoNodo; 
            
        // Caso 2. Cuando el elemento a insertar es menor o = al primero.
        } else if (cabeza.getDato().getTelefono() >= dato.getTelefono()){
            // pregunta si la cabeza con el dato del telefono es mayor al dato
            // que voy a ingresar.
            nuevoNodo.setSiguiente(cabeza); // La nueva caja le asigno la cabeza para agregarla a la lista.
            cabeza = nuevoNodo; // le asgino la cabeza al nuevo nodo que agregue.
            
        // Caso 3. Cuando el elemento a insertar es mayor al primero.
        } else {
            // Si es mayor hay que recorrer la lista
            Nodo aux = cabeza; // Creacion de variable temporal y lo igualo a la cabeza para recorrerla.
            // Pregunta primero si no esta vacia la lista, despues pregunta que 
            // si el dato a ingresar es mayor al dato que ya esta en la lista
            while (aux.getSiguiente() != null && aux.getSiguiente().getDato().getTelefono() < dato.getTelefono()) {                
                aux = aux.getSiguiente(); // Mientras sea menor avance.
            }
            // Luego del ciclo el aux se queda una posicion antes del lugar
            // donde se va a insertar el nuevo elemento.
            nuevoNodo.setSiguiente(aux.getSiguiente()); // Enlaza el nuevo nodo a su lugar en la lista
            aux.setSiguiente(nuevoNodo); // Enlaza la lista al nuevo nodo.
        }
    }
    
    public void eliminarNodo(String nombreEliminar){
        
        // primero buscar elemento a eliminar
        Nodo actual = cabeza;
        Nodo anterior = null;
        while (actual != null && !actual.getDato().getNombre().equals(nombreEliminar)) {   
            anterior = actual;
            actual = actual.getSiguiente();
        }
        // Caso 1: No se encuentra el elemento a eliminar
        if (actual == null) 
            return;
            
        // Caso 2: Cuando quiero eliminar el primer elemento de la lista 
        if (anterior == null) // Significa que quiero eliminar al primero porque no hay anterior
            cabeza = cabeza.getSiguiente();
        
        // Caso 3: Cuando quiero eliminar otro elemento que no sea el primero.
        else 
            anterior.setSiguiente(actual.getSiguiente());
    }
    
    public boolean buscarContacto(String nombre){
        Nodo aux = cabeza;
        while (aux != null) {            
            if (aux.getDato().getNombre().equals(nombre)) 
                return true;
            else 
                aux = aux.getSiguiente();
        }
        return false;
    }
    
    public void mostrarContactos(){
        Nodo temporal = cabeza;
        
        while (temporal != null) {            
            System.out.println("Nombre: " + temporal.getDato().getNombre() 
                    + "\n" + "Telefono: " + temporal.getDato().getTelefono());
            temporal = temporal.getSiguiente();
        }
    }
    
    
}
