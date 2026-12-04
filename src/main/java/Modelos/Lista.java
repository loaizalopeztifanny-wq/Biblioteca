/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author User
 */
public class Lista{
    private Nodo raiz;
    private Nodo temporal;

    public Lista() {
        raiz = null;
        temporal = null;
    }
    
    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    public Nodo getTemporal() {
        return temporal;
    }

    public void setTemporal(Nodo temporal) {
        this.temporal = temporal;
    }
    
    public void IngresarElemento(Usuario usuario){
        if (raiz == null){
            raiz = new Nodo (usuario,null);
        }else {
           temporal = raiz ;
           while (temporal.getSiguiente()!= null){
               temporal = temporal.getSiguiente();
           } 
        }
        
        temporal.setSiguiente(new Nodo(usuario,null));
    }
}
