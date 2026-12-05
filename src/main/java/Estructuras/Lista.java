/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructuras;

/**
 *
 * @author User
 */
import java.io.Serializable;

public class Lista<T> implements Serializable {
    private Nodo<T> raiz;
    private Nodo<T> temporal;

    public Lista() {
        raiz = null;
        temporal = null;
    }

    public Nodo<T> getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo<T> raiz) {
        this.raiz = raiz;
    }

    public Nodo<T> getTemporal() {
        return temporal;
    }

    public void setTemporal(Nodo<T> temporal) {
        this.temporal = temporal;
    }

    public void ingresarElemento(T dato) {
        if (raiz == null) {
            raiz = new Nodo<>(dato, null);
        } else {
            temporal = raiz;
            while (temporal.getSiguiente() != null) {
                temporal = temporal.getSiguiente();
            }
            temporal.setSiguiente(new Nodo<>(dato, null)); // Ahora sí adentro del else
        }
    }
}