/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyecto_pa1;

import Listas.ListaReproduccion; // Importa la clase que contiene la lógica de la lista doblemente enlazada
import datos.Cancion; // Importa la clase que representa una canción
import javax.swing.JOptionPane; // Importa JOptionPane para mostrar diálogos

public class Proyecto_PA1 {

    public static void main(String[] args) {
        ListaReproduccion lista = new ListaReproduccion(); // Se crea una lista de reproducción vacía
        int op; // Variable para guardar la opción del menú

        do {
            op = opciones();  // Muestra el menú y almacena la opción ingresada
            switch (op) {
                case 1 -> op_agregar_cancion(lista); // Llama a la función para agregar una canción
                case 2 -> JOptionPane.showMessageDialog(null, lista.reproducirActual()); // Reproduce la canción actual
                case 3 -> JOptionPane.showMessageDialog(null, lista.siguienteCancion()); // Reproduce la siguiente canción
                case 4 -> JOptionPane.showMessageDialog(null, lista.anteriorCancion()); // Reproduce la canción anterior
                case 5 -> JOptionPane.showMessageDialog(null, lista.mostrarListaCompleta()); // Muestra toda la lista
                case 6 -> op_buscar_cancion(lista); // Busca una canción por su título
                case 7 -> JOptionPane.showMessageDialog(null, lista.irAlFinal()); // Mueve el puntero al final de la lista
                case 8 -> JOptionPane.showMessageDialog(null, "Total de canciones: " + lista.contarCanciones()); // Muestra cuántas canciones hay
                case 9 -> {
                    lista.vaciarLista(); // Vacía toda la lista
                    JOptionPane.showMessageDialog(null, "Lista vaciada.");
                }
                case 10 -> op_eliminar_cancion(lista); // Elimina una canción por su título
                case 11 -> {
                    lista.ordenarAZ(); // Ordena las canciones de A a Z
                    JOptionPane.showMessageDialog(null, "Ordenado A-Z.");
                }
                case 12 -> {
                    lista.ordenarZA(); // Ordena las canciones de Z a A
                    JOptionPane.showMessageDialog(null, "Ordenado Z-A.");
                }
                case 13 -> {
                    lista.ordenarAleatorio(); // Ordena las canciones aleatoriamente
                    JOptionPane.showMessageDialog(null, "Ordenado Aleatoriamente.");
                }
                case 14 -> JOptionPane.showMessageDialog(null, "Adiós."); // Finaliza el programa
                default -> JOptionPane.showMessageDialog(null, "Opción inválida."); // Opción no válida
            }
        } while (op != 14); // Sale del programa si elige la opción 14
    }

    // Función que muestra el menú principal y devuelve la opción elegida por el usuario
    static int opciones() {
        String menu = "=== MENU LISTA DE REPRODUCCIÓN ===\n"
                + "1 - Agregar canción\n"
                + "2 - Reproducir actual\n"
                + "3 - Siguiente canción\n"
                + "4 - Anterior canción\n"
                + "5 - Mostrar lista completa\n"
                + "6 - Buscar canción por título\n"
                + "7 - Ir al final de la lista\n"
                + "8 - Contar canciones\n"
                + "9 - Vaciar lista\n"
                + "10 - Eliminar canción por título\n"
                + "11 - Ordenar A-Z\n"
                + "12 - Ordenar Z-A\n"
                + "13 - Ordenar Aleatoriamente\n"
                + "14 - Salir";
        return Integer.parseInt(JOptionPane.showInputDialog(menu)); // Pide al usuario que ingrese una opción y la convierte en entero
    }

    // Función para agregar una canción a la lista
    static void op_agregar_cancion(ListaReproduccion lista) {
        String titulo = JOptionPane.showInputDialog("Título:"); // Pide el título
        String artista = JOptionPane.showInputDialog("Artista:"); // Pide el artista
        Cancion c = new Cancion(titulo, artista); // Crea una nueva canción
        lista.agregarCancion(c); // Agrega la canción a la lista
        JOptionPane.showMessageDialog(null, "Canción agregada: " + c.mostrar()); // Muestra mensaje de éxito
    }

    // Función para buscar una canción
    static void op_buscar_cancion(ListaReproduccion lista) {
        String buscar = JOptionPane.showInputDialog("Buscar título:"); // Pide el título a buscar
        String resultado = lista.buscarPorTitulo(buscar); // Busca la canción en la lista
        JOptionPane.showMessageDialog(null, resultado); // Muestra el resultado
    }

    // Función para eliminar una canción
    static void op_eliminar_cancion(ListaReproduccion lista) {
        String titulo = JOptionPane.showInputDialog("Ingrese el título de la canción a eliminar:"); // Pide el título
        String mensaje = lista.eliminarCancionPorTitulo(titulo); // Elimina la canción y guarda el mensaje de resultado
        JOptionPane.showMessageDialog(null, mensaje); // Muestra el mensaje
    }
}