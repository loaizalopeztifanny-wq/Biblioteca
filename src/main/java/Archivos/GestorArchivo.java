/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Archivos;

/**
 *
 * @author ASUS
 */
import java.io.*;

public class GestorArchivo<T> {
    private String nombreArchivo;

    public GestorArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void guardar(T objeto) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            salida.writeObject(objeto);
            System.out.println("218391298 fjdewfdus");

        } catch (IOException e) {
            System.out.println("Error al guardar " + nombreArchivo + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public T cargar() {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            return null; // Si es la primera vez que se ejecuta, aún no hay archivo
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            System.out.println("218391298 fjdewfdus");

            return (T) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar " + nombreArchivo + ": " + e.getMessage());
            return null;
        }
    }
}
