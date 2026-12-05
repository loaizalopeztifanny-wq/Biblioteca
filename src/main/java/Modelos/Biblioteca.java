
package Modelos;

import Archivos.GestorArchivo;
import java.io.Serializable;
import Estructuras.Lista;

public class Biblioteca implements Serializable {

    private String nombre;
    private String direccion;

    private Lista<Usuario> listaUsuarios;
    private Lista<Recurso> listaRecursos;
    private Lista<Prestamo> listaPrestamos;

    public Biblioteca() {
        this.listaUsuarios = new Lista<>();
        this.listaRecursos = new Lista<>();
        this.listaPrestamos = new Lista<>();
    }

    public void guardar() {
        GestorArchivo<Biblioteca> gestor =
                new GestorArchivo<>("biblioteca.dat");

        gestor.guardar(this);
    }

    public void cargar() {
        GestorArchivo<Biblioteca> gestor =
                new GestorArchivo<>("biblioteca.dat");

        gestor.cargar();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public Lista<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public Lista<Recurso> getListaRecursos() {
        return listaRecursos;
    }

    public Lista<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }
    
}
