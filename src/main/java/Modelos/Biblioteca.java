/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import Estructuras.Lista;

/**
 *
 * @author User
 */
public class Biblioteca {
    private String nombre;
    private String direccion;
    private Lista listaUsuarios;

    public Biblioteca() {
        this.listaUsuarios = new Lista();
    }
    
    public Lista <Usuario> getListaUsuarios() {
        return listaUsuarios;
    }
    
}
