/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;  // Define el paquete donde se encuentra esta clase

// Representa una canción con título y artista
public class Cancion {
    
    private String titulo;   // Atributo privado que almacena el título de la canción
    private String artista;  // Atributo privado que almacena el nombre del artista

    // Constructor que inicializa los atributos con los valores dados
    public Cancion(String titulo, String artista) {
        this.titulo = titulo;     // Asigna el título proporcionado al atributo
        this.artista = artista;   // Asigna el artista proporcionado al atributo
    }

    // Método público que devuelve el título de la canción
    public String getTitulo() {
        return titulo;  // Retorna el valor del atributo titulo
    }

    // Método público que devuelve el nombre del artista
    public String getArtista() {
        return artista; // Retorna el valor del atributo artista
    }

    // Método que devuelve una representación en texto de la canción: "Título - Artista"
    public String mostrar() {
        return titulo + " - " + artista;  // Concatena el título y artista en un solo texto
    }
}