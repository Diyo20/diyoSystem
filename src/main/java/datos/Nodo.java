/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package datos; // Define el paquete donde se encuentra esta clase

// Nodo doble que contiene una canción y enlaces al anterior y siguiente nodo
public class Nodo {
    
    private Cancion cancion;    // Objeto Cancion almacenado en este nodo
    private Nodo siguiente;     // Enlace al siguiente nodo en la lista
    private Nodo anterior;      // Enlace al nodo anterior en la lista

    // Constructor que recibe una canción y la guarda en el nodo
    public Nodo(Cancion cancion) {
        this.cancion = cancion; // Asigna la canción recibida al atributo interno
    }

    // Devuelve el objeto Cancion almacenado en el nodo
    public Cancion getCancion() {
        return cancion;
    }

    // Asigna un nuevo objeto Cancion al nodo
    public void setCancion(Cancion cancion) {
        this.cancion = cancion;
    }

    // Devuelve el nodo siguiente
    public Nodo getSiguiente() {
        return siguiente;
    }

    // Asigna un nodo como siguiente a este
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    // Devuelve el nodo anterior
    public Nodo getAnterior() {
        return anterior;
    }

    // Asigna un nodo como anterior a este
    public void setAnterior(Nodo anterior) {
        this.anterior = anterior;
    }
}
