/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import java.io.Serializable;

/**
 *
 * @author User
 */
public class Biblioteca implements Serializable{
    private String nombre;
    private String direccion;
    private Lista listaUsuarios;
    private Lista listaRecursos;
    private Lista listaPrestamos;
    
    public Biblioteca() {
        this.listaUsuarios = new Lista();
        this.listaRecursos = new Lista();
        this.listaPrestamos = new Lista();
    }
    
    public void guardar() {
        GestorArchivo<Biblioteca> gestor = new GestorArchivo<>("biblioteca.dat");
        gestor.guardar(this);
    }
    public void cargar() {
        GestorArchivo<Biblioteca> gestor = new GestorArchivo<>("biblioteca.dat");
        gestor.cargar();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public Lista getListaUsuarios() {
        return listaUsuarios;
    }

    public Lista getListaRecursos() {
        return listaRecursos;
    }

    public Lista getListaPrestamos() {
        return listaPrestamos;
    }
    
}
