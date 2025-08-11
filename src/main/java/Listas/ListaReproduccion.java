/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Listas;

import datos.Cancion; // Importamos la clase Cancion
import datos.Nodo;   // Importamos la clase Nodo

public class ListaReproduccion {
    private Nodo inicio; // Nodo que representa el inicio de la lista
    private Nodo actual; // Nodo que representa la cancion actual en reproduccion

    // Metodo para agregar una cancion al final de la lista
    public void agregarCancion(Cancion datos) {
        Nodo nuevo = new Nodo(datos); // Creamos un nuevo nodo con la cancion
        if (inicio == null) {         // Si la lista esta vacia
            inicio = nuevo;           // El nuevo nodo es el inicio
            actual = nuevo;           // Y tambien es la cancion actual
        } else {
            Nodo temp = inicio;       // Empezamos desde el inicio
            while (temp.getSiguiente() != null) {
                temp = temp.getSiguiente(); // Recorremos hasta el final
            }
            temp.setSiguiente(nuevo);      // Enlazamos el ultimo con el nuevo
            nuevo.setAnterior(temp);       // Y el nuevo con el anterior
        }
    }

    // Devuelve el texto de la cancion actual
    public String reproducirActual() {
        if (actual != null) {
            return "Reproduciendo: " + actual.getCancion().mostrar(); // Mostrar actual
        } else {
            return "No hay canciones."; // Si no hay canciones
        }
    }

    // Pasa a la siguiente cancion
    public String siguienteCancion() {
        if (actual != null && actual.getSiguiente() != null) {
            actual = actual.getSiguiente(); // Avanza
            return reproducirActual();      // Reproduce nueva actual
        } else {
            return "No hay siguiente cancion.";
        }
    }

    // Retrocede a la cancion anterior
    public String anteriorCancion() {
        if (actual != null && actual.getAnterior() != null) {
            actual = actual.getAnterior(); // Retrocede
            return reproducirActual();     // Reproduce nueva actual
        } else {
            return "No hay cancion anterior.";
        }
    }

    // Muestra toda la lista de canciones
    public String mostrarListaCompleta() {
        if (inicio == null) return "Lista vacia.";

        String datos = "";
        Nodo temp = inicio; // Recorremos desde el inicio
        while (temp != null) {
            if (temp == actual) {
                datos += ">> " + temp.getCancion().mostrar() + " (actual)\n"; // Marca actual
            } else {
                datos += "   " + temp.getCancion().mostrar() + "\n";
            }
            temp = temp.getSiguiente();
        }
        return datos;
    }

    // Busca una cancion por titulo
    public String buscarPorTitulo(String tituloBuscado) {
        Nodo temp = inicio;
        while (temp != null) {
            if (temp.getCancion().getTitulo().toLowerCase().contains(tituloBuscado.toLowerCase())) {
                return "Cancion encontrada:\n" + temp.getCancion().mostrar();
            }
            temp = temp.getSiguiente();
        }
        return "Cancion no encontrada.";
    }

    // Va al final de la lista y actualiza el nodo actual
    public String irAlFinal() {
        if (inicio == null) return "La lista esta vacia.";

        Nodo temp = inicio;
        while (temp.getSiguiente() != null) {
            temp = temp.getSiguiente(); // Recorremos hasta el final
        }
        actual = temp; // Ahora el actual es el ultimo
        return "Ahora estas en la ultima cancion: " + actual.getCancion().mostrar();
    }

    // Cuenta cuantas canciones hay en la lista
    public int contarCanciones() {
        int contador = 0;
        Nodo temp = inicio;
        while (temp != null) {
            contador++;
            temp = temp.getSiguiente();
        }
        return contador;
    }

    // Elimina todas las canciones
    public void vaciarLista() {
//        inicio = null; // Borra el inicio
        actual = null; // Borra el actual
    }

    // Elimina una cancion por titulo
    public String eliminarCancionPorTitulo(String titulo) {
        if (inicio == null) return "La lista esta vacia.";

        Nodo temp = inicio;
        while (temp != null) {
            if (temp.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                if (temp == inicio && temp.getSiguiente() == null) {
                    // Solo una cancion
                    inicio = null;
                    actual = null;
                } else if (temp == inicio) {
                    // Es la primera
                    inicio = temp.getSiguiente();
                    inicio.setAnterior(null);
                    if (actual == temp) actual = inicio;
                } else if (temp.getSiguiente() == null) {
                    // Es la ultima
                    temp.getAnterior().setSiguiente(null);
                    if (actual == temp) actual = temp.getAnterior();
                } else {
                    // Esta en medio
                    temp.getAnterior().setSiguiente(temp.getSiguiente());
                    temp.getSiguiente().setAnterior(temp.getAnterior());
                    if (actual == temp) actual = temp.getSiguiente();
                }
                return "Cancion eliminada: " + temp.getCancion().mostrar();
            }
            temp = temp.getSiguiente();
        }
        return "Cancion no encontrada.";
    }

    // Ordena de A-Z segun el titulo
    public void ordenarAZ() {
        if (inicio == null || inicio.getSiguiente() == null) return;

        boolean cambio;
        do {
            cambio = false;
            Nodo temp = inicio;
            while (temp.getSiguiente() != null) {
                String actualTitulo = temp.getCancion().getTitulo();
                String siguienteTitulo = temp.getSiguiente().getCancion().getTitulo();
                if (actualTitulo.compareToIgnoreCase(siguienteTitulo) > 0) {
                    Cancion aux = temp.getCancion();
                    temp.setCancion(temp.getSiguiente().getCancion());
                    temp.getSiguiente().setCancion(aux);
                    cambio = true;
                }
                temp = temp.getSiguiente();
            }
        } while (cambio);
    }

    // Ordena de Z-A segun el titulo
    public void ordenarZA() {
        if (inicio == null || inicio.getSiguiente() == null) return;

        boolean cambio;
        do {
            cambio = false;
            Nodo temp = inicio;
            while (temp.getSiguiente() != null) {
                String actualTitulo = temp.getCancion().getTitulo();
                String siguienteTitulo = temp.getSiguiente().getCancion().getTitulo();
                if (actualTitulo.compareToIgnoreCase(siguienteTitulo) < 0) {
                    Cancion aux = temp.getCancion();
                    temp.setCancion(temp.getSiguiente().getCancion());
                    temp.getSiguiente().setCancion(aux);
                    cambio = true;
                }
                temp = temp.getSiguiente();
            }
        } while (cambio);
    }

    // Ordena aleatoriamente sin usar Math.random()
    public void ordenarAleatorio() {
        int total = contarCanciones();
        if (total <= 1) return;

        int[] indices = new int[total];
        for (int i = 0; i < total; i++) indices[i] = i;

        for (int i = total - 1; i > 0; i--) {
            int j = (int) (System.nanoTime() % (i + 1));
            int aux = indices[i];
            indices[i] = indices[j];
            indices[j] = aux;
        }

        Cancion[] canciones = new Cancion[total];
        Nodo temp = inicio;
        for (int i = 0; i < total; i++) {
            canciones[i] = temp.getCancion();
            temp = temp.getSiguiente();
        }

        temp = inicio;
        for (int i = 0; i < total; i++) {
            temp.setCancion(canciones[indices[i]]);
            temp = temp.getSiguiente();
        }
    }
}