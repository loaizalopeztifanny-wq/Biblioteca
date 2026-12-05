/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

<<<<<<< HEAD
import java.io.Serializable;
=======
import Estructuras.Lista;
>>>>>>> 309ed4c235d109b439cefc77c957f0b016da9c74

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
    
<<<<<<< HEAD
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
=======
    public Lista <Usuario> getListaUsuarios() {
>>>>>>> 309ed4c235d109b439cefc77c957f0b016da9c74
        return listaUsuarios;
    }

    public Lista getListaRecursos() {
        return listaRecursos;
    }

    public Lista getListaPrestamos() {
        return listaPrestamos;
    }
    
}
